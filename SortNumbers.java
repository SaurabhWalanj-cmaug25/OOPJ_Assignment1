import java.util.Scanner;

class SortNumbers {
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number1: ");
        int num1 = sc.nextInt();
		System.out.print("Enter Number2: ");
        int num2 = sc.nextInt();
		System.out.print("Enter Number3: ");
        int num3 = sc.nextInt();
		int temp ;	
		
		if (num1>num2){
			temp = num1;
			num1= num2;
			num2 = temp;
		}
		else if (num1>num3){
			temp = num1;
			num1= num3;
			num3 = temp;
		}
		else if (num2>num3){
			temp = num2;
			num2= num3;
			num3 = temp;
		}
	
	System.out.println("Assending Order is :" + " " + num1 + " " + num2 + " " + num3);
    }
}
