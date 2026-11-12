public class Main {

    public static void main(String[] args) {

        // Create an object
        WaterFixture shower =
            new WaterFixture("Shower", "Bathroom");

        // Display fixture details
        System.out.println("Fixture Name: " + shower.getName());

        System.out.println("Location: " + shower.getLocation());

        // Display water usage
        System.out.println("Water Usage: " +
            shower.calculateWaterUsage());
    }
}