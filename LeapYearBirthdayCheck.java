import java.util.Scanner;

public class LeapYearBirthdayCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = input.nextInt();

        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " its leap year.");
        } else {
            System.out.println(year + " its not a leap year.");
        }
    }
}
