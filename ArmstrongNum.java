import java.util.Scanner;

class ArmstrongNum {
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Num ");
		int num = sc.nextInt();
		int sum = 0;
		int originalNum = num;
		
		while(num!=0){
			int digit = num % 10 ;
			int digitCube = digit*digit*digit;
			sum = sum + digitCube;
			num = num /10;
		}
		
		if (sum==originalNum){
			System.out.println("Its Armstrong Number");
		}
		else 
			System.out.println("Not Armstrong Number");
	}
	
}