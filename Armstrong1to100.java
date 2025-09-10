import java.util.Scanner;

class Armstrong1to100{
	public static void main(String[] args){
		
		
		
		for(int i=100;i<=500;i++){
			
			int num = i ;
			int originalNum = i;
			int sum = 0;
			
			while(num!=0){
				int digit = num % 10 ;
				int digitCube = digit*digit*digit;
				sum = sum + digitCube;
				num = num /10;
			}
			if (sum == originalNum){
				System.out.println( i+ "is Armstrong Number");
			}
		
		
		}	
	}
}