public abstract class LaboratoryTest {
    protected String name;
    protected double value;
    protected String unit;

    public LaboratoryTest (String name, double value, String unit) {
        this.name = name;
        this.value = value;
        this.unit = unit;
    }

    public abstract String getResults();

    @Override
    public String toString() {
        return String.format("%-25s %.2f %-10s [%s]", name, value, unit, getResults());
    }
}
