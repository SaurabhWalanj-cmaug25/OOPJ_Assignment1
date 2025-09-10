import java.util.Scanner;

public class HighSalary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary for Company 1: ");
        int companyOne = input.nextInt();

        System.out.print("Enter salary for Company 2: ");
        int companyTwo = input.nextInt();

        System.out.print("Enter salary for Company 3: ");
        int companyThree = input.nextInt();

        if (companyOne > companyTwo && companyOne > companyThree) {
            System.out.println("Company 1 offers the highest salary.");
        } else if (companyTwo > companyOne && companyTwo > companyThree) {
            System.out.println("Company 2 offers the highest salary.");
        } else if (companyThree > companyOne && companyThree > companyTwo) {
            System.out.println("Company 3 offers the highest salary.");
        } else {
            System.out.println("Two or more companies offer the same highest salary.");
        }
    }
}
