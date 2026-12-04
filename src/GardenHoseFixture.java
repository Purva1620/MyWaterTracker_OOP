
 // Subclass of WaterFixture representing a garden hose.
 // Calculates water usage (litres) using flow rate (L/min) * watering duration (minutes).
 
public class GardenHoseFixture extends WaterFixture {
    private double flowRatePerMinute;
    private double wateringMinutes;

    
     // Constructs a GardenHoseFixture with attributes.
     
    public GardenHoseFixture(String fixtureName, String location, double flowRatePerMinute, double wateringMinutes) {
        super(fixtureName, location);
        setFlowRatePerMinute(flowRatePerMinute);
        setWateringMinutes(wateringMinutes);
    }

    public double getFlowRatePerMinute() {
        return flowRatePerMinute;
    }

    
     // flow rate in litres per minute; must be greater than zero.
     
    public void setFlowRatePerMinute(double flowRatePerMinute) {
        if (flowRatePerMinute <= 0) {
            throw new IllegalArgumentException("Flow rate must be greater than zero.");
        }
        this.flowRatePerMinute = flowRatePerMinute;
    }

    public double getWateringMinutes() {
        return wateringMinutes;
    }

    
     // Watering duration in minutes; cannot be negative.
     
    public void setWateringMinutes(double wateringMinutes) {
        if (wateringMinutes < 0) {
            throw new IllegalArgumentException("Watering duration cannot be negative.");
        }
        this.wateringMinutes = wateringMinutes;
    }

    
     // Overrides WaterFixture.calculateWaterUsage() to compute garden hose usage in litres.
     
    @Override
    public double calculateWaterUsage() {
        return flowRatePerMinute * wateringMinutes;
    }

    
     // Estimates monthly water savings (30 days) by trimming daily watering minutes.
     
    public double estimateMonthlySavingsLitres(double savedMinutesPerDay) {
        if (savedMinutesPerDay <= 0) {
            return 0.0;
        }
        double effectiveSavedMinutes = Math.min(savedMinutesPerDay, wateringMinutes);
        return flowRatePerMinute * effectiveSavedMinutes * 30.0;
    }

    @Override
    public String toString() {
        return String.format("Garden Hose: %s | Location: %s | Flow: %.1f L/min | Time: %.1f min | Usage: %.1f L",
                getFixtureName(), getLocation(), flowRatePerMinute, wateringMinutes, calculateWaterUsage());
    }
}
