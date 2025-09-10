import java.util.Scanner;

public class ChechGardenShape {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        int length = input.nextInt();

        System.out.print("Enter breadth: ");
        int breadth = input.nextInt();

        if (length == breadth) || (length > breadth) {
            System.out.println("Square garden");
        } else {
            System.out.println("Rectangle garden");
        }
    }
}
