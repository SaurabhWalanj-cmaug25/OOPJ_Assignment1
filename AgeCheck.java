import java.util.Scanner;

public class AgeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter age of Friend 1: ");
        int friendOne = input.nextInt();

        System.out.print("Enter age of Friend 2: ");
        int friendTwo = input.nextInt();

        System.out.print("Enter age of Friend 3: ");
        int friendThree = input.nextInt();

        int oldestAge = Math.max(friendOne, Math.max(friendTwo, friendThree));
        int youngestAge = Math.min(friendOne, Math.min(friendTwo, friendThree));

        if (oldestAge == friendOne) {
            System.out.println("Oldest: Friend 1");
        } else if (oldestAge == friendTwo) {
            System.out.println("Oldest: Friend 2");
        } else {
            System.out.println("Oldest: Friend 3");
        }

        if (youngestAge == friendOne) {
            System.out.println("Youngest: Friend 1");
        } else if (youngestAge == friendTwo) {
            System.out.println("Youngest: Friend 2");
        } else {
            System.out.println("Youngest: Friend 3");
        }
    }
}
