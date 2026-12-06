// Purva
// Calculates water usage in Litres(L) using flow rate (L/min) * duration (minutes)
 
public class ShowerFixture extends WaterFixture {
    private double flowRatePerMinute;
    private double minutesUsed;

    
     // Constructs a ShowerFixture with attributes.
     
    public ShowerFixture(String fixtureName, String location, double flowRatePerMinute, double minutesUsed) {

        super(fixtureName, location); // same as waterFixture(Parent class)

        setFlowRatePerMinute(flowRatePerMinute);
        setMinutesUsed(minutesUsed);
    }

    public double getFlowRatePerMinute() {
        return flowRatePerMinute;
    }

    // Setting flow rate in litres per minute and it must be greater than zero.
     
    public void setFlowRatePerMinute(double flowRatePerMinute) {
        if (flowRatePerMinute <= 0) {
            System.out.println("Flow rate must be greater than zero.");
        }
        this.flowRatePerMinute = flowRatePerMinute;
    }

    public double getMinutesUsed() {
        return minutesUsed;
    }

    // Sets shower duration in minutes; cannot be negative.
      
    public void setMinutesUsed(double minutesUsed) {
        if (minutesUsed < 0) {
            System.out.println("Usage duration cannot be negative.");
        }
        this.minutesUsed = minutesUsed;
    }

    // Overrides WaterFixture.calculateWaterUsage() to calculate shower usage in litres.
     
    @Override
    public double calculateWaterUsage() {
        return flowRatePerMinute * minutesUsed;
    }

    // Estimating monthly water savings (30 days) by trimming daily shower minutes.
     
    public double estimateMonthlySavingsLitres(double savedMinutesPerDay) {
        if (savedMinutesPerDay <= 0) {
            return 0.0;
        }
        double effectiveSavedMinutes = Math.min(savedMinutesPerDay, minutesUsed);
        return flowRatePerMinute * effectiveSavedMinutes * 30.0;
    }

    @Override
    public String toString() {
        return String.format("Shower: %s | Location: %s | Flow: %.1f L/min | Time: %.1f min | Usage: %.1f L",
                getFixtureName(), getLocation(), flowRatePerMinute, minutesUsed, calculateWaterUsage());
    }
}
