
public class SavingTipsAdvisor {

    /**
     * Finds the household's biggest water user and prints a few
     * practical ways to reduce water consumption.
     */
    public void giveSavingTips(Household household) {

        // Check whether the household exists and contains fixture data.
        // If no data is available, display a message and stop the method.
        if (household == null || household.getFixtures() == null || household.getFixtures().isEmpty()) {
            System.out.println("There isn't any water usage data to review yet.");
            return;
        }

        // Display the heading for the water-saving recommendations.
        System.out.println("\n===== WATER-SAVING TIPS =====");

        // Find the fixture that has the highest water consumption.
        WaterFixture highest = household.findHighestUsage();

        // Check whether a fixture with the highest usage was found.
        // If no fixture is found, display a message and stop the method.
        if (highest == null) {
            System.out.println("We couldn't identify a fixture with the highest usage.");
            return;
        }

        // Display the name of the fixture that consumes the most water.
        System.out.println("Your biggest water user is: "
                + highest.getFixtureName());

        // Check if the highest-consuming fixture is a shower.
        // If true, display suggestions specifically for reducing shower usage.
        if (highest instanceof ShowerFixture) {
            System.out.println("\nA few ideas to save water:");
            System.out.println("1. Try shortening your shower by two minutes.");
            System.out.println("2. Consider installing a water-saving showerhead.");
            System.out.println("3. Turn off the water while you lather or shampoo.");

        // Check if the highest-consuming fixture is a garden hose.
        // If true, display suggestions for reducing garden water usage.
        } else if (highest instanceof GardenHoseFixture) {
            System.out.println("\nA few ideas to save water:");
            System.out.println("1. Water the garden for a little less time.");
            System.out.println("2. Water plants early in the morning to reduce evaporation.");
            System.out.println("3. Use a watering can for smaller areas.");

        } else {
            // Display general water-saving suggestions if the fixture
            // does not belong to either of the two recognised fixture types.
            System.out.println("\nA few ways to use less water:");
            System.out.println("1. Keep an eye on your household's water use.");
            System.out.println("2. Turn off taps and avoid running water unnecessarily.");
        }

        // Calculate the total water consumption of all household fixtures.
        double totalUsage = household.calculateTotalUsage();

        // Display the total household water consumption in litres
        // with two decimal places.
        System.out.printf("\nTotal household usage: %.2f L%n", totalUsage);

        // Check whether the total household water usage exceeds 5000 litres.
        if (totalUsage > 5000) {

            // Display a warning and encourage the household to reduce usage.
            System.out.println("Your water use is on the high side.");
            System.out.println("Try a few of these changes to bring it down.");

        } else {

            // Encourage the household if its water usage is
            // within the 5000-litre threshold.
            System.out.println("Your water use is looking good. Keep it up!");
        }
    }
}
