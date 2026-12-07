public class ToiletFixture extends WaterFixture {

    private double litresPerFlush;
    private int numberOfFlushes;

    public ToiletFixture(String name, String location,
                         double litresPerFlush, int numberOfFlushes) {
        super(name, location);              // reuse the parent's validation
        setLitresPerFlush(litresPerFlush);
        setNumberOfFlushes(numberOfFlushes);
    }

    public double getLitresPerFlush() { return litresPerFlush; }
    public int getNumberOfFlushes() { return numberOfFlushes; }

    public void setLitresPerFlush(double litresPerFlush) {
        if (litresPerFlush <= 0) {
            throw new IllegalArgumentException("Litres per flush must be greater than 0.");
        }
        this.litresPerFlush = litresPerFlush;
    }

    public void setNumberOfFlushes(int numberOfFlushes) {
        if (numberOfFlushes <= 0) {
            throw new IllegalArgumentException("Number of flushes must be greater than 0.");
        }
        this.numberOfFlushes = numberOfFlushes;
    }

    @Override
    public double calculateWaterUsage() {
        return litresPerFlush * numberOfFlushes;
    }

    @Override
    public String toString() {
        return String.format("Toilet '%s' (%s): %.1f L/flush x %d flushes = %.1f L",
                getFixtureName(), getLocation(), litresPerFlush, numberOfFlushes, calculateWaterUsage());
    }
}
