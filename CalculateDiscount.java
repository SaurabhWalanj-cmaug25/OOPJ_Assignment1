import java.util.Scanner;

public class CalculateDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total amount: ");
        float Amount = input.nextDouble();

        float finalCost;
        if (Amount > 1000) {
            finalCost = purchaseAmount - (purchaseAmount * 0.10);
        } else {
            finalCost = purchaseAmount;
        }

        System.out.println("Final cost after discount is: " + finalCost);
    }
}
