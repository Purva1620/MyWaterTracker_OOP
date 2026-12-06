//Purva

// Calculates water usage in Litres(L) using flow rate (L/min) * watering duration (minutes).
 
public class GardenHoseFixture extends WaterFixture {
    private double flowRatePerMinute;
    private double wateringMinutes;

    
     // Constructs a GardenHoseFixture with attributes.
     
    public GardenHoseFixture(String fixtureName, String location, double flowRatePerMinute, double wateringMinutes) {
        
        //calling constructor from superclass - waterFixture(--common attributes--)
        super(fixtureName, location); 
        setFlowRatePerMinute(flowRatePerMinute);
        setWateringMinutes(wateringMinutes);
    }

    public double getFlowRatePerMinute() {
        return flowRatePerMinute;
    }

    
     // flow rate in litres per minute and it must be greater than zero.
     
    public void setFlowRatePerMinute(double flowRatePerMinute) {
        if (flowRatePerMinute <= 0) {
            System.out.println("Flow rate must be greater than zero.");
        }
        this.flowRatePerMinute = flowRatePerMinute;
    }

    public double getWateringMinutes() {
        return wateringMinutes;
    }

    
     // Watering duration in minutes and it cannot be negative.
     
    public void setWateringMinutes(double wateringMinutes) {
        if (wateringMinutes < 0) {
            System.out.println("Watering duration cannot be negative.");
        }
        this.wateringMinutes = wateringMinutes;
    }

    
     // Overrides WaterFixture.calculateWaterUsage() to calculate garden hose usage in litres.
     
    @Override
    public double calculateWaterUsage() {
        return flowRatePerMinute * wateringMinutes;
    }

    
     // Estimating monthly water savings (30 days) by trimming daily watering minutes.
     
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
