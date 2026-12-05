import java.util.Scanner;

public class WaterTrackerApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create a household 
        System.out.println("WELCOME TO WATER TRACKER");
        System.out.print("What is your household name?");
        String householdName = input.nextLine();

        Household household = new Household(householdName);
        SavingTipsAdvisor advisor = new SavingTipsAdvisor();

        // Ask for the price of water.
        System.out.print("Enter the water tariff (RM per 1,000 litres): ");
        double tariff = input.nextDouble();

        int choice;

        // Keep showing the menu until the user chooses to exit.
        do {
            System.out.println("WATER TRACKER");
            System.out.println("1. Add a shower");
            System.out.println("2. Add a garden hose");
            System.out.println("3. View all fixtures");
            System.out.println("4. View water usage report");
            System.out.println("5. Get water-saving tips");
            System.out.println("6. Exit");

            System.out.print("\nWhat would you like to do? ");
            choice = input.nextInt();
            input.nextLine(); 

            switch (choice) {
                case 1:
                    // Collect details and add a shower fixture.
                    System.out.println("\n--- Add a Shower ---");

                    System.out.print("Enter a name for the shower: ");
                    String showerName = input.nextLine();

                    System.out.print("Where is it located? ");
                    String showerLocation = input.nextLine();

                    System.out.print("Enter its flow rate (L/min): ");
                    double showerFlow = input.nextDouble();

                    System.out.print("How many minutes is it used? ");
                    double showerMinutes = input.nextDouble();
                    input.nextLine(); 

                    WaterFixture shower = new ShowerFixture(showerName, showerLocation, showerFlow, showerMinutes);

                    household.addFixture(shower);
                    System.out.println("Shower added to your household.");
                    break;

                case 2:
                    // Add a garden hose fixture.
                    System.out.println("\nAdd a Garden Hose");

                    System.out.print("Enter a name for the hose: ");
                    String hoseName = input.nextLine();

                    System.out.print("Where is it located? ");
                    String hoseLocation = input.nextLine();

                    System.out.print("Enter its flow rate (L/min): ");
                    double hoseFlow = input.nextDouble();

                    System.out.print("How many minutes is it used for watering? ");
                    double hoseMinutes = input.nextDouble();
                    input.nextLine(); 

                    WaterFixture hose = new GardenHoseFixture( hoseName, hoseLocation, hoseFlow, hoseMinutes);

                    household.addFixture(hose);
                    System.out.println("Garden hose added to your household.");
                    break;

                case 3:
                    // Show the fixtures currently being tracked.
                    household.displayFixtures();
                    break;

                case 4:
                    // Display the water usage report for a 30-day period.
                    household.displayWaterReport(30, tariff);
                    break;

                case 5:
                    // Provide tips based on the household's water usage.
                    advisor.giveSavingTips(household);
                    break;

                case 6:
                    // Thank the user before closing the application.
                    System.out.println("\nThanks for using Water Tracker, " + householdName + "!");
                    System.out.println("Every small effort helps save water.");
                    break;

                default:
                    System.out.println("That isn't a menu option. Please choose a number from 1 to 6.");
            }

        } while (choice != 6);

        // Close the scanner when the program is finished.
        input.close();
    }
}