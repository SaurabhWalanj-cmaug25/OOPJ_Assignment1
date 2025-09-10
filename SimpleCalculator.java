import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number1: ");
        float first = sc.nextfloat();

        System.out.print("Enter number2: ");
        float second = sc.nextfloat();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        if (operator == '+') {
            System.out.println("Result: " + (first + second));
        } else if (operator == '-') {
            System.out.println("Result: " + (first - second));
        } else if (operator == '*') {
            System.out.println("Result: " + (first * second));
        } else if (operator == '/') {
            if (second != 0) {
                System.out.println("Result: " + (first / second));
            } else {
                System.out.println("Division by zero not allowed");
            }
        } else {
            System.out.println("Invalid operator");
        }
    }
}
