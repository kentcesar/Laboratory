public class Lipid extends LaboratoryTest{
    public Lipid(String name, double value){
        super(name, value, "mmol/L");
    }

    @Override
    public String getResults() {
        switch (name) {
            case "TTL CHOLESTEROL": return value < 5.2 ? "NORMAL" : (value < 6.2 ? "BORDERLINE" : "HIGH");
            case "HDL":             return value >= 1.0 ? "NORMAL" : "LOW";
            case "LDL":             return value < 2.6 ? "OPTIMAL" : (value < 3.4 ? "NORMAL" : "HIGH");
            case "TRIGLYCERIDES":   return value < 1.7 ? "NORMAL" : (value < 5.6 ? "BORDERLINE" : "HIGH");
            default:                return "N/A";
        }
    }
}
