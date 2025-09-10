import java.util.Scanner;

public class StudentCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Mars: ");
        int marks = input.nextInt();

        if (marks >= 35) {
            System.out.println("Square garden");
        } else {
            System.out.println("Rectangle garden");
        }
    }
}