import java.util.Scanner;

public class GreatestOfTwo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter score Test 1: ");
        int testOne = input.nextInt();

        System.out.print("Enter score Test 2: ");
        int testTwo = input.nextInt();

        if (testOne > testTwo) {
            System.out.println("Test 1 has higher score.");
        } else if (testTwo > testOne) {
            System.out.println("Test 2 has higher score.");
        } else {
            System.out.println("Both tests have equal score.");
        }
    }
}
