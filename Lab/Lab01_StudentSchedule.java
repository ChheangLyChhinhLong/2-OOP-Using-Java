/**
 * Displays a student's profile and weekly class schedule.
 *
 * @author ChhinhLong ChheangLy
 * @version 1.0
 */
public class Lab01_StudentSchedule {
    public static void main(String[] args) {
        String border = "==================================================";
        String divider = "--------------------------------------------------";

        System.out.println(border);
        System.out.println("              STUDENT WEEKLY SCHEDULE             ");
        System.out.println(border);

        System.out.printf("%-9s: %s (ID: %s)%n", "Student", "ChhinhLong ChheangLy", "BBU-IT-2026-001");
        System.out.printf("%-9s: %s - Year %d%n", "Major", "Information Technology (A3IT-A)", 2);
        System.out.println(divider);

        System.out.printf("%-12s %-13s %-16s %s%n", "Day", "Time", "Subject", "Room");
        System.out.println(divider);

        System.out.printf("%-12s %-13s %-16s %s%n", "Tuesday", "07:30-10:40", "OOP Using Java", "Lab 06");
        System.out.printf("%-12s %-13s %-16s %s%n", "Wednesday", "07:30-10:40", "Computer Sys Ad", "Lab 06");
        System.out.printf("%-12s %-13s %-16s %s%n", "Thursday", "07:30-10:40", "UX / UI Design", "Lab 01");

        System.out.println(border);
    }
}