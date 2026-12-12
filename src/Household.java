//Zaid

import java.util.ArrayList;

// Represents a household that tracks registered WaterFixture objects, calculates
// total/average water usage and estimated water bills, checks fixture usage limits,
// and generates a summary water usage report.

public class Household {

    private String householdName;

    private ArrayList<WaterFixture> fixtures;

    
     // Constructs a Household with the given name and an empty list of fixtures.
     
    public Household(String householdName) {
        this.householdName = householdName;
        fixtures = new ArrayList<>();
    }
    public String getHouseholdName() {
        return householdName;
    }
    public void setHouseholdName(String householdName) {
        if (householdName != null && !householdName.trim().isEmpty()) {
            this.householdName = householdName;
        }
    }

    
    // Returns the list of fixtures registered to the household.
    public ArrayList<WaterFixture> getFixtures() {
        return fixtures;
    }

    // Adds a non-null WaterFixture to the household and confirms addition.
    public void addFixture(WaterFixture fx) {
        if (fx != null) {
            fixtures.add(fx);
            System.out.println("Fixture added successfully!");
        }
    }

     // Calculates total water usage (in litres) across all registered fixtures
    public double calculateTotalUsage() {
        double t = 0;

        // Loop through each fixture and accumulate its calculated water consumption.
        for (WaterFixture f : fixtures) {
            t += f.calculateWaterUsage();
        }

        return t;
    }

    
    // Calculates average daily water usage over a given number of days.
    public double calculateDailyAverage(int days) {
        if (days <= 0) return 0;

        return calculateTotalUsage() / days;
    }

    public WaterFixture findHighestUsage() {
        if (fixtures.isEmpty()) return null;

        // Start with the first fixture as the current maximum.
        WaterFixture max_fx = fixtures.get(0);

        // Compare remaining fixtures against the current highest usage.
        for (WaterFixture f : fixtures) {
            if (f.calculateWaterUsage() > max_fx.calculateWaterUsage()) {
                max_fx = f;
            }
        }

        return max_fx;
    }

    
    // Calculates estimated water cost in RM from total litres and tariff (RM per 1,000 L / m^3).
    public double calculateEstimatedCost(double tariff) {
        if (tariff < 0) return 0;

        return (calculateTotalUsage() / 1000.0) * tariff;
    }

    
     // Displays all fixtures currently registered to the household.
    public void displayFixtures() {
        if (fixtures.isEmpty()) {
            System.out.println("No fixtures available.");
            return;
        }

        System.out.println("\n===== Household Fixtures =====");

        for (WaterFixture fixture : fixtures) {
            System.out.println(fixture);
        }
    }

    private void displayFixtureLimitWarnings() {
        boolean warningDisplayed = false;

        for (WaterFixture fixture : fixtures) {
            boolean exceeded = false;

            if (fixture instanceof ShowerFixture) {
                exceeded = fixture.calculateWaterUsage() > 120;
            } else if (fixture instanceof GardenHoseFixture) {
                exceeded = fixture.calculateWaterUsage() > 100;
            } else if (fixture instanceof ToiletFixture) {
                ToiletFixture toilet = (ToiletFixture) fixture;
                exceeded = toilet.getLitresPerFlush() > 10;
            } else if (fixture instanceof ApplianceFixture) {
                ApplianceFixture appliance = (ApplianceFixture) fixture;
                exceeded = appliance.getLitresPerCycle() > 90;
            }

            if (exceeded) {
                if (!warningDisplayed) {
                    System.out.println("\n===== FIXTURE USAGE WARNINGS =====");
                    warningDisplayed = true;
                }

                System.out.println("You have exceeded the limit. Please restrain the "
                        + fixture.getFixtureName() + " usage.");
            }
        }

        if (!warningDisplayed) {
            System.out.println("\nNo individual fixture usage limits have been exceeded.");
        }
    }
    public void displayWaterReport(int days, double tariff) {
        System.out.println("\n===== WATER USAGE REPORT =====");

        System.out.println("Household: " + householdName);

        displayFixtures();

        System.out.println("------------------------------");

        System.out.printf("Total Water Usage: %.2f L%n", calculateTotalUsage());
        System.out.printf("Daily Average: %.2f L%n", calculateDailyAverage(days));
        System.out.printf("Estimated Cost: RM %.2f%n", calculateEstimatedCost(tariff));

        // Evaluates individual fixture thresholds independently of the 5,000 L household total.
        displayFixtureLimitWarnings();

        WaterFixture h = findHighestUsage();

        if (h != null) {
            System.out.println("Highest Consumption: " + h.getFixtureName());
        }
    }
}
