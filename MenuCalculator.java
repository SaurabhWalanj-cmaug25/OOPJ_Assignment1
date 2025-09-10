import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select operation:");
        System.out.println("1 - Addition");
        System.out.println("2 - Subtraction");
        System.out.println("3 - Multiplication");
        System.out.println("4 - Division");

        int choice = sc.nextInt();

        System.out.print("Enter first number: ");
        float first = sc.nextfloat();

        System.out.print("Enter second number: ");
        float second = sc.nextfloat();

        switch (choice) {
            case 1:
                System.out.println("Result: " + (first + second));
                break;
            case 2:
                System.out.println("Result: " + (first - second));
                break;
            case 3:
                System.out.println("Result: " + (first * second));
                break;
            case 4:
                if (second != 0) {
                    System.out.println("Result: " + (first / second));
                } else {
                    System.out.println("Division by zero not allowed");
                }
                break;
            default:
                System.out.println("Invalid operation");
        }
    }
}
