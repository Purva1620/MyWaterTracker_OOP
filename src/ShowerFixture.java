
 // Subclass of WaterFixture representing a household shower.
 // Calculates water usage (litres) using flow rate (L/min) * duration (minutes).
 
public class ShowerFixture extends WaterFixture {
    private double flowRatePerMinute;
    private double minutesUsed;

    
     // Constructs a ShowerFixture with attributes.
     
    public ShowerFixture(String fixtureName, String location, double flowRatePerMinute, double minutesUsed) {
        super(fixtureName, location);
        setFlowRatePerMinute(flowRatePerMinute);
        setMinutesUsed(minutesUsed);
    }

    public double getFlowRatePerMinute() {
        return flowRatePerMinute;
    }

    
     // Sets flow rate in litres per minute; must be greater than zero.
     
    public void setFlowRatePerMinute(double flowRatePerMinute) {
        if (flowRatePerMinute <= 0) {
            throw new IllegalArgumentException("Flow rate must be greater than zero.");
        }
        this.flowRatePerMinute = flowRatePerMinute;
    }

    public double getMinutesUsed() {
        return minutesUsed;
    }

    
     // Sets shower duration in minutes; cannot be negative.
     
    public void setMinutesUsed(double minutesUsed) {
        if (minutesUsed < 0) {
            throw new IllegalArgumentException("Usage duration cannot be negative.");
        }
        this.minutesUsed = minutesUsed;
    }

    
     // Overrides WaterFixture.calculateWaterUsage() to compute shower usage in litres.
     
    @Override
    public double calculateWaterUsage() {
        return flowRatePerMinute * minutesUsed;
    }

    
     // Estimates monthly water savings (30 days) by trimming daily shower minutes.
     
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
