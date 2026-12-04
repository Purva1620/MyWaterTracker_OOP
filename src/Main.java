public class Main {
    public static void main(String[] args) {
        WaterFixture shower = new ShowerFixture("Master Bath Shower", "Master Bedroom", 9.5, 10);
        WaterFixture hose = new GardenHoseFixture("Front Yard Hose", "Garden", 12.0, 15);

        WaterFixture[] fixtures = { shower, hose };

        System.out.println("=== Water Fixture Test Output ===");
        for (WaterFixture fixture : fixtures) {
            System.out.println(fixture);
            System.out.println("High consumption (>100 L) " + fixture.isHighConsumption(100.0));
        }

        ShowerFixture masterShower = (ShowerFixture) shower;
        System.out.printf("Estimated monthly savings (2 min/day): %.1f L%n",
                masterShower.estimateMonthlySavingsLitres(2.0));
    }
}