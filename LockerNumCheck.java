import java.util.Scanner;

public class LockerNumCheckLockerNumCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter locker num: ");
        int lockerNumber = input.nextInt();

        if (lockerNumber % 2 == 0) {
            System.out.println("Even locker ");
        } else {
            System.out.println("Odd locker ");
        }
    }
}
