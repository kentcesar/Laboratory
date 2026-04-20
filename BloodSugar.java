public class BloodSugar extends LaboratoryTest{
    private boolean inSugar;

    public BloodSugar(String name, double value, boolean inSugar) {
        super(name, value, "mmol/L");
        this.inSugar = inSugar;
    }

    @Override
    public String getResults(){
        if (inSugar){
            if (value < 3.9) return "Low";
            if (value <= 5.5) return "Normal";
            if (value <= 6.9) return "Pre-Diabetic";
            return "High";
        } else {
            if (value < 3.9) return "Low";
            if (value <= 7.8) return "Normal";
            return "High";
        }
    }
}
