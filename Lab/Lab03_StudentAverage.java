import java.util.Scanner;

/**
 * Calculates a student's total and average score.
 *
 * @author ChhinhLong ChheangLy
 * @version 1.0
 */
public class Lab03_StudentAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID  : ");
        String studentId = sc.nextLine();

        System.out.print("Enter Full Name   : ");
        String fullName = sc.nextLine();

        System.out.print("Java Score        : ");
        double javaScore = sc.nextDouble();

        System.out.print("Database Score    : ");
        double databaseScore = sc.nextDouble();

        System.out.print("Web Design Score  : ");
        double webScore = sc.nextDouble();

        System.out.print("Math Score        : ");
        double mathScore = sc.nextDouble();

        double total = javaScore + databaseScore + webScore + mathScore;
        double average = total / 4.0;
        boolean passed = average >= 50.0;
        boolean honorRoll = average >= 85.0;

        System.out.println("---------------------------------");
        System.out.printf("Student   : %s (%s)%n", fullName, studentId);
        System.out.printf("Total     : %.2f / 400.00%n", total);
        System.out.printf("Average   : %.2f%n", average);
        System.out.println("Passed?   : " + passed);
        System.out.println("Honor?    : " + honorRoll);

        sc.close();
    }
}
