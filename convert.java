import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator (SGPA to CGPA) ===");

        // Student info
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        String roll = sc.nextLine();

        // Number of semesters
        System.out.print("Enter number of semesters completed: ");
        int numSemesters = sc.nextInt();

        double[] sgpas = new double[numSemesters];
        double total = 0;

        // Input SGPA for each semester
        for (int i = 0; i < numSemesters; i++) {
            System.out.print("Enter SGPA for Semester " + (i + 1) + ": ");
            sgpas[i] = sc.nextDouble();

            // Validation
            if (sgpas[i] < 0.0 || sgpas[i] > 10.0) {
                System.out.println("Invalid SGPA. Enter a value between 0 and 10.");
                i--; // repeat input
            } else {
                total += sgpas[i];
            }
        }

        double cgpa = total / numSemesters;

        // Display result
        System.out.println("\n--- Result ---");
        System.out.println("Name       : " + name);
        System.out.println("Roll No.   : " + roll);
        System.out.println("Semesters  : " + numSemesters);
        System.out.printf("Final CGPA : %.2f\n", cgpa);
        System.out.println("Grade      : " + getGrade(cgpa));

        sc.close();
    }

    // Convert CGPA to letter grade
    public static String getGrade(double cgpa) {
        if (cgpa >= 9) return "A+";
        else if (cgpa >= 8) return "A";
        else if (cgpa >= 7) return "B+";
        else if (cgpa >= 6) return "B";
        else if (cgpa >= 5) return "C";
        else if (cgpa >= 4) return "D";
        else return "F";
    }
}
