
import java.util.ArrayList;

public class Household {

    // Stores the name of the household.
    private String householdName;

    // Stores a list of water fixtures belonging to the household.
    private ArrayList<WaterFixture> fixtures;

    // Constructor to initialise the household name and empty fixture list.
    public Household(String householdName) {
        this.householdName = householdName;
        fixtures = new ArrayList<>();
    }

    // Returns the household name.
    public String getHouseholdName() {
        return householdName;
    }

    // Updates the household name if the new name is not empty or null.
    public void setHouseholdName(String householdName) {
        if (householdName != null && !householdName.trim().isEmpty()) {
            this.householdName = householdName;
        }
    }

    // Returns the list of fixtures registered to the household.
    public ArrayList<WaterFixture> getFixtures() {
        return fixtures;
    }

    // Adds a new fixture to the household if the fixture is not null.
    public void addFixture(WaterFixture fx) {
        if (fx != null) {
            fixtures.add(fx);
            System.out.println("Fixture added successfully!");
        }
    }

    // Calculates the total water consumption of all household fixtures.
    public double calculateTotalUsage() {
        double t = 0;

        // Loop through each fixture and add its water consumption.
        for (WaterFixture f : fixtures) {
            t += f.calculateWaterUsage();
        }

        return t;
    }

    // Calculates the average daily water consumption over a given number of days.
    public double calculateDailyAverage(int days) {

        // Return zero if the number of days is invalid.
        if (days <= 0) return 0;

        return calculateTotalUsage() / days;
    }

    // Finds and returns the fixture with the highest water consumption.
    public WaterFixture findHighestUsage() {

        // Return null if the household has no registered fixtures.
        if (fixtures.isEmpty()) return null;

        // Assume the first fixture has the highest usage initially.
        WaterFixture max_fx = fixtures.get(0);

        // Compare the water consumption of all fixtures.
        for (WaterFixture f : fixtures) {
            if (f.calculateWaterUsage() > max_fx.calculateWaterUsage()) {
                max_fx = f;
            }
        }

        // Return the fixture with the highest water consumption.
        return max_fx;
    }

    // Calculates the estimated water bill based on the given tariff.
    public double calculateEstimatedCost(double tariff) {

        // Return zero if the tariff is negative.
        if (tariff < 0) return 0;

        // Convert litres into cubic metres before calculating the cost.
        return (calculateTotalUsage() / 1000.0) * tariff;
    }

    // Displays all fixtures registered to the household.
    public void displayFixtures() {

        // Check whether the fixture list is empty.
        if (fixtures.isEmpty()) {
            System.out.println("No fixtures available.");
            return;
        }

        System.out.println("\n===== Household Fixtures =====");

        // Display each fixture in the household.
        for (WaterFixture fixture : fixtures) {
            System.out.println(fixture);
        }
    }

    // Displays a complete water usage report for the household.
    public void displayWaterReport(int days, double tariff) {

        System.out.println("\n===== WATER USAGE REPORT =====");

        // Display the household name.
        System.out.println("Household: " + householdName);

        // Display all registered fixtures.
        displayFixtures();

        System.out.println("------------------------------");

        // Display the total water consumption.
        System.out.printf("Total Water Usage: %.2f L%n", calculateTotalUsage());

        // Display the average daily water consumption.
        System.out.printf("Daily Average: %.2f L%n", calculateDailyAverage(days));

        // Display the estimated water bill.
        System.out.printf("Estimated Cost: RM %.2f%n", calculateEstimatedCost(tariff));

        // Find the fixture with the highest water consumption.
        WaterFixture h = findHighestUsage();

        // Display the fixture name if a fixture is available.
        if (h != null) {
            System.out.println("Highest Consumption: " + h.getFixtureName());
        }
    }
}
