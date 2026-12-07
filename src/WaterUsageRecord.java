import java.time.LocalDate;

//One dated usage entry for one fixture
//Household will hold the list of records

public class WaterUsageRecord {

    private LocalDate date;
    private WaterFixture fixture;
    private double litresUsed;

    //Records a usage amount typed in directly by the user.
    public WaterUsageRecord(LocalDate date, WaterFixture fixture, double litresUsed) {
        setDate(date);
        setFixture(fixture);
        setLitresUsed(litresUsed);
    }

    //fixture.calculateWaterUsage() runs the subclass version

    public WaterUsageRecord(LocalDate date, WaterFixture fixture) {
        this(date, fixture, (fixture == null) ? 0 : fixture.calculateWaterUsage());
    }

    public LocalDate getDate() { return date; }
    public WaterFixture getFixture() { return fixture; }
    public double getLitresUsed() { return litresUsed; }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be empty.");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date cannot be in the future.");
        }
        this.date = date;
    }

    public void setFixture(WaterFixture fixture) {
        if (fixture == null) {
            throw new IllegalArgumentException("A record must belong to a fixture.");
        }
        this.fixture = fixture;
    }

    public void setLitresUsed(double litresUsed) {
        if (litresUsed < 0) {
            throw new IllegalArgumentException("Water usage cannot be negative.");
        }
        this.litresUsed = litresUsed;
    }

    @Override
    public String toString() {
        return String.format("%s | %-18s | %8.1f L", date, fixture.getFixtureName(), litresUsed);
    }
}
