import java.util.Scanner;

public class gradecalc {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Enter Attendance score: ");
        double attendance = input.nextDouble();

        System.out.print("Enter Lab Work 1 grade: ");
        double lab1 = input.nextDouble();

        System.out.print("Enter Lab Work 2 grade: ");
        double lab2 = input.nextDouble();

        System.out.print("Enter Lab Work 3 grade: ");
        double lab3 = input.nextDouble();

        // Computations
        double labAverage = (lab1 + lab2 + lab3) / 3;
        double classStanding = (attendance * 0.40) + (labAverage * 0.60);

        double requiredPass = (75 - (classStanding * 0.30)) / 0.70;
        double requiredExcellent = (100 - (classStanding * 0.30)) / 0.70;

        // Output
        System.out.println("\n--- PRELIM GRADE COMPUTATION ---");
        System.out.println("Attendance Score: " + attendance);
        System.out.println("Lab Work 1: " + lab1);
        System.out.println("Lab Work 2: " + lab2);
        System.out.println("Lab Work 3: " + lab3);
        System.out.printf("Lab Work Average: %.2f\n", labAverage);
        System.out.printf("Class Standing: %.2f\n", classStanding);

        System.out.printf("\nRequired Prelim Exam Score to PASS (75): %.2f\n", requiredPass);
        System.out.printf("Required Prelim Exam Score for EXCELLENT (100): %.2f\n", requiredExcellent);

        // Remarks
        if (requiredPass > 100) {
            System.out.println("\nRemarks: It is not possible to pass based on current class standing.");
        } else if (requiredPass <= 0) {
            System.out.println("\nRemarks: You already passed based on class standing.");
        } else {
            System.out.println("\nRemarks: You need the shown Prelim Exam score to pass.");
        }

        input.close();
    }
}
