public class Electrolyte extends LaboratoryTest {
    public Electrolyte(String name, double value) {
        super(name, value, "mmol/L");
    }

    @Override
    public String getResults() {
        switch (name) {
            case "SODIUM":     return (value >= 136 && value <= 145) ? "NORMAL" : (value < 136 ? "LOW" : "HIGH");
            case "POTASSIUM":  return (value >= 3.5 && value <= 5.1) ? "NORMAL" : (value < 3.5 ? "LOW" : "HIGH");
            case "CHLORIDE":   return (value >= 98  && value <= 106) ? "NORMAL" : (value < 98  ? "LOW" : "HIGH");
            case "T CALCIUM":  return (value >= 2.1 && value <= 2.6) ? "NORMAL" : (value < 2.1 ? "LOW" : "HIGH");
            case "I CALCIUM":  return (value >= 1.1 && value <= 1.4) ? "NORMAL" : (value < 1.1 ? "LOW" : "HIGH");
            default:           return "N/A";
        }
    }
}