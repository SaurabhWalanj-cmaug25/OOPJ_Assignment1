import java.util.Scanner;

class CharTypeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number1: ");
        int num1 = sc.nextInt();
		System.out.print("Enter Number2: ");
        int num2 = sc.nextInt();

        if (num1%2 == 0 && num2%2 ==0) {
            System.out.println("Both are Even");
        } 
       else if (num1%2 != 0 && num2%2 !=0) {
            System.out.println("Both are Odd");
        }
        else {
            System.out.println("Mixed");
        }
    }
}
