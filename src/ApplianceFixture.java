// Water used = litres per cycle x number of cycles.
public class ApplianceFixture extends WaterFixture {

    private double litresPerCycle; 
    private int numberOfCycles;     

    public ApplianceFixture(String name, String location,
                            double litresPerCycle, int numberOfCycles) {
        super(name, location);
        setLitresPerCycle(litresPerCycle);
        setNumberOfCycles(numberOfCycles);
    }

    public double getLitresPerCycle() { return litresPerCycle; }
    public int getNumberOfCycles() { return numberOfCycles; }

    public void setLitresPerCycle(double litresPerCycle) {
        if (litresPerCycle <= 0) {
            throw new IllegalArgumentException("Litres per cycle must be greater than 0.");
        }
        this.litresPerCycle = litresPerCycle;
    }

    public void setNumberOfCycles(int numberOfCycles) {
        if (numberOfCycles <= 0) {
            throw new IllegalArgumentException("Number of cycles must be greater than 0.");
        }
        this.numberOfCycles = numberOfCycles;
    }

    @Override
    public double calculateWaterUsage() {
        return litresPerCycle * numberOfCycles;
    }

    @Override
    public String toString() {
        return String.format("Appliance '%s' (%s): %.1f L/cycle x %d cycles = %.1f L",
                getFixtureName(), getLocation(), litresPerCycle, numberOfCycles, calculateWaterUsage());
    }
}
