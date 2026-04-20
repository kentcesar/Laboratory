import java.util.Scanner;

public class LabChecker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter Patient information.");

        System.out.print("Enter Name: ");
        String name = scan.nextLine();

        System.out.print("Enter Age: ");
        double age = scan.nextDouble();
        scan.nextLine();

        System.out.print("Enter Sex: ");
        String gender = scan.nextLine();

        Laboratory lab = new Laboratory(name, age, gender);
        
        System.out.println("How many checkups?");
        System.out.print("Enter input: ");
        int size = scan.nextInt();
        scan.nextLine();
        
        
        LaboratoryTest[] tests = new LaboratoryTest[size];

        for (int i = 0; i < size; i++) {
            System.out.println("\n+++LABORATORY+++");
            System.out.println("- Bloodsugar -");
            System.out.println("1. FBS          \n2. RBS\n");
            System.out.println("- Lipid -");
            System.out.println("3. TTL CHOLESTEROL \n4. HDL          \n5. LDL          \n6. TRIGLYCERIDES\n");
            System.out.println("- Kidney -");
            System.out.println("7. CREATININE   \n8. URIC ACID    \n9. BUN\n");
            System.out.println("- Liver -");
            System.out.println("10. AST/SGOT    \n11. ALT/SGPT\n");
            System.out.println("- Electrolye -");
            System.out.println("12. SODIUM      \n13. POTASSIUM   \n14. CHLORIDE");
            System.out.println("15. T CALCIUM   \n16. I CALCIUM");
            System.out.print("Enter choice " + (i + 1) + ": ");
            int choice = scan.nextInt();
            scan.nextLine();

            System.out.print("Enter value: ");
            double value = scan.nextDouble();
            scan.nextLine();

            // ✅ Each case creates the appropriate child object
            switch (choice) {
                case 1:  tests[i] = new BloodSugar("FBS", value, true);              break;
                case 2:  tests[i] = new BloodSugar("RBS", value, false);             break;
                case 3:  tests[i] = new Lipid("TTL CHOLESTEROL", value);             break;
                case 4:  tests[i] = new Lipid("HDL", value);                         break;
                case 5:  tests[i] = new Lipid("LDL", value);                         break;
                case 6:  tests[i] = new Lipid("TRIGLYCERIDES", value);               break;
                case 7:  tests[i] = new Kidney("CREATININE", value, gender);         break;
                case 8:  tests[i] = new Kidney("URIC ACID", value, gender);          break;
                case 9:  tests[i] = new Kidney("BUN", value, gender);                break;
                case 10: tests[i] = new Liver("AST/SGOT", value);                    break;
                case 11: tests[i] = new Liver("ALT/SGPT", value);                    break;
                case 12: tests[i] = new Electrolyte("SODIUM", value);                break;
                case 13: tests[i] = new Electrolyte("POTASSIUM", value);             break;
                case 14: tests[i] = new Electrolyte("CHLORIDE", value);              break;
                case 15: tests[i] = new Electrolyte("T CALCIUM", value);             break;
                case 16: tests[i] = new Electrolyte("I CALCIUM", value);             break;
                default:
                    System.out.println("Invalid choice. Slot left empty.");
                    i--; // re-prompt this slot
            }
        }


        System.out.println("\n--- Laboratory Result ---");
        System.out.println("Name : " + lab.getName());
        System.out.println("Age  : " + lab.getAge());
        System.out.println("Sex  : " + lab.getGender());
        System.out.println("-".repeat(55));
        System.out.printf("%-25s %-10s %-10s %s%n", "TEST", "VALUE", "UNIT", "STATUS");
        System.out.println("-".repeat(55));

        for (LaboratoryTest test : tests) {
            if (test != null) System.out.println(test); // calls overridden toString()
        }

        scan.close();
    }
}