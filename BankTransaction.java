import java.util.Scanner;

public class BankTransaction {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter amount: ");
        int transaction = input.nextInt();

        if (transaction > 0) {
            System.out.println("Deposit transaction.");
        } else  (transaction < 0) {
            System.out.println("Withdrawal transaction.");
       
    }
}
