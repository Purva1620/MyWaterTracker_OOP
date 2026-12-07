//cost = litres / 1000 x rate per cubic metre
public class WaterTariff {

    public static final double DEFAULT_RATE_PER_CUBIC_METRE = 2.00;

    private double ratePerCubicMetre;

    public WaterTariff() {
        this(DEFAULT_RATE_PER_CUBIC_METRE);
    }

    public WaterTariff(double ratePerCubicMetre) {
        setRatePerCubicMetre(ratePerCubicMetre);
    }

    public double getRatePerCubicMetre() { return ratePerCubicMetre; }

    public void setRatePerCubicMetre(double ratePerCubicMetre) {
        if (ratePerCubicMetre < 0) {
            throw new IllegalArgumentException("Tariff rate cannot be negative.");
        }
        this.ratePerCubicMetre = ratePerCubicMetre;
    }

    public double calculateCost(double litres) {
        if (litres < 0) {
            throw new IllegalArgumentException("Litres cannot be negative.");
        }
        return litres / 1000.0 * ratePerCubicMetre;
    }

    @Override
    public String toString() {
        return String.format("RM %.2f per cubic metre", ratePerCubicMetre);
    }
}
