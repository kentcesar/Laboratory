public class Liver extends LaboratoryTest {
    public Liver(String name, double value) {
        super(name, value, "U/L");
    }

    @Override
    public String getResults() {
        switch (name) {
            case "AST/SGOT": return value <= 40 ? "NORMAL" : "HIGH";
            case "ALT/SGPT": return value <= 56 ? "NORMAL" : "HIGH";
            default:         return "N/A";
        }
    }
}