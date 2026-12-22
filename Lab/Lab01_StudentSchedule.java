/**
 * Displays student information and a weekly class schedule.
 *
 * @author ChhinhLong ChheangLy
 * @version 1.0
 */
public class Lab01_StudentSchedule {
    public static void main(String[] args) {
        String border = "==================================================";
        String divider = "--------------------------------------------------";

        System.out.println(border);
        System.out.println("          STUDENT WEEKLY SCHEDULE");
        System.out.println(border);

        System.out.printf("%-9s: %s (ID: %s)%n", "Student", "Sokha Chan", "IT-2026-015");
        System.out.printf("%-9s: %s - Year %d%n", "Major", "Computer Science", 1);
        System.out.println(divider);

        System.out.printf("%-12s %-13s %-16s %s%n", "Day", "Time", "Subject", "Room");
        System.out.println(divider);

        System.out.printf("%-12s %-13s %-16s %s%n", "Monday", "07:30-10:30", "Java & OOP", "Lab-02");
        System.out.printf("%-12s %-13s %-16s %s%n", "Wednesday", "13:30-16:30", "Database SQL", "Lab-01");
        System.out.printf("%-12s %-13s %-16s %s%n", "Friday", "07:30-10:30", "Web Design", "Lab-03");

        System.out.println(border);
    }
}