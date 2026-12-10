
import java.util.Scanner;

public class Watertracker {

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
        input.nextLine();

        int choice;

        // Keep showing the menu until the user chooses to exit.
        do {
            System.out.println("\nWATER TRACKER");
            System.out.println("1. Add a shower");
            System.out.println("2. Add a garden hose");
            System.out.println("3. Add a toilet");
            System.out.println("4. Add an appliance");
            System.out.println("5. View all fixtures");
            System.out.println("6. View water usage report");
            System.out.println("7. Get water-saving tips");
            System.out.println("8. Exit");

            System.out.print("\nWhat would you like to do? ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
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

                    WaterFixture shower = new ShowerFixture(
                            showerName, showerLocation,
                            showerFlow, showerMinutes);

                    household.addFixture(shower);
                    System.out.println("Shower added to your household.");
                    break;

                case 2:
                    System.out.println("\n--- Add a Garden Hose ---");

                    System.out.print("Enter a name for the hose: ");
                    String hoseName = input.nextLine();

                    System.out.print("Where is it located? ");
                    String hoseLocation = input.nextLine();

                    System.out.print("Enter its flow rate (L/min): ");
                    double hoseFlow = input.nextDouble();

                    System.out.print("How many minutes is it used for watering? ");
                    double hoseMinutes = input.nextDouble();
                    input.nextLine();

                    WaterFixture hose = new GardenHoseFixture(
                            hoseName, hoseLocation,
                            hoseFlow, hoseMinutes);

                    household.addFixture(hose);
                    System.out.println("Garden hose added to your household.");
                    break;

                case 3:
                    System.out.println("\n--- Add a Toilet ---");

                    System.out.print("Enter a name for the toilet: ");
                    String toiletName = input.nextLine();

                    System.out.print("Where is it located? ");
                    String toiletLocation = input.nextLine();

                    System.out.print("Enter litres used per flush: ");
                    double litresPerFlush = input.nextDouble();

                    System.out.print("Enter the number of flushes: ");
                    int numberOfFlushes = input.nextInt();
                    input.nextLine();

                    WaterFixture toilet = new ToiletFixture(
                            toiletName, toiletLocation,
                            litresPerFlush, numberOfFlushes);

                    household.addFixture(toilet);
                    System.out.println("Toilet added to your household.");
                    break;

                case 4:
                    System.out.println("\n--- Add an Appliance ---");

                    System.out.print("Enter the appliance name: ");
                    String applianceName = input.nextLine();

                    System.out.print("Where is it located? ");
                    String applianceLocation = input.nextLine();

                    System.out.print("Enter water used per cycle (L): ");
                    double litresPerCycle = input.nextDouble();

                    System.out.print("Enter the number of cycles: ");
                    int numberOfCycles = input.nextInt();
                    input.nextLine();

                    WaterFixture appliance = new ApplianceFixture(
                            applianceName, applianceLocation,
                            litresPerCycle, numberOfCycles);

                    household.addFixture(appliance);
                    System.out.println("Appliance added to your household.");
                    break;

                case 5:
                    // Display all fixtures added to the household.
                    household.displayFixtures();
                    break;

                case 6:
                    // Display the water usage report.
                    household.displayWaterReport(30, tariff);
                    break;

                case 7:
                    // Provide water-saving tips.
                    advisor.giveSavingTips(household);
                    break;

                case 8:
                    System.out.println("\nThanks for using Water Tracker, "
                            + householdName + "!");
                    System.out.println("Every small effort helps save water.");
                    break;

                default:
                    System.out.println(
                            "That isn't a menu option. Please choose a number from 1 to 8.");
            }

        } while (choice != 8);

        // Close the scanner.
        input.close();
    }
}
