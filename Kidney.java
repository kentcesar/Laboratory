public class Kidney extends LaboratoryTest {
    private String gender;

    public Kidney(String name, double value, String gender) {
        super(name, value, "µmol/L");
        this.gender = gender.toLowerCase();
    }

    @Override
    public String getResults() {
        switch (name) {
            case "CREATININE":
                if (gender.equals("male"))
                return (value >= 62 && value <= 115) ? "NORMAL" : (value < 62 ? "LOW" : "HIGH");

                else
                return (value >= 53 && value <= 97)  ? "NORMAL" : (value < 53 ? "LOW" : "HIGH");

            case "URIC ACID":
                if (gender.equals("male"))
                return (value >= 214 && value <= 488) ? "NORMAL" : (value < 214 ? "LOW" : "HIGH");

                else
                return (value >= 137 && value <= 393) ? "NORMAL" : (value < 137 ? "LOW" : "HIGH");
                
            case "BUN":
            return (value >= 2.5 && value <= 7.1) ? "NORMAL" : (value < 2.5 ? "LOW" : "HIGH");

            default:
            return "N/A";
        }
    }
}