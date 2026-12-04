// Base class representing a general household water fixture (SDG 6).

public class WaterFixture {
    private String fixtureName;
    private String location;


    // Constructs a WaterFixture with validated name and location.
     
    public WaterFixture(String fixtureName, String location) {
        setFixtureName(fixtureName);
        setLocation(location);
    }

    public String getFixtureName() {
        return fixtureName;
    }
   

    
     // Sets the fixture name; rejects null or blank values.
     
    public void setFixtureName(String fixtureName) {
        if (fixtureName == null || fixtureName.trim().isEmpty()) {
            throw new IllegalArgumentException("Fixture name cannot be empty.");
        }
        this.fixtureName = fixtureName.trim();
    }

    public String getLocation() {
        return location;
    }

    
     // Sets the location in the house; defaults to "Unspecified" if blank.
     
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            this.location = "Unspecified";
        } else {
            this.location = location.trim();
        }
    }

    
     //Calculates water usage in litres.
     // Subclasses override this method with fixture-specific formulas.
     
    public double calculateWaterUsage() {
        return 0.0;
    }

    
     // Identifies whether usage exceeds a given litre threshold.
     
    public boolean isHighConsumption(double thresholdLitres) {
        if (thresholdLitres < 0) {
            throw new IllegalArgumentException("Threshold cannot be negative.");
        }
        return calculateWaterUsage() > thresholdLitres;
    }

    public String toString() {
        return String.format("%s (%s) - %.2f L", fixtureName, location, calculateWaterUsage());
    }
}