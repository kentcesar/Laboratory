public class Laboratory {
    private String name;
    private double age;
    private String gender;

    public Laboratory(String name, double age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // ✅ These are the missing methods
    public String getName() {
        return name;
    }

    public double getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }
}