import java.util.Scanner;

public class DayType {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter day type (1–Workday, 2–Weekend): ");
        int dayType = input.nextInt();

        if (dayType == 1) {
            System.out.println("It’s workday. Time to work.");
        } else if (dayType == 2) {
            System.out.println("It’s weekend. No work today.");
        } else {
            System.out.println("Invalid choice");
        }
    }
}
