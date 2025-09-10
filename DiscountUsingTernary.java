import java.util.Scanner;

class DiscountUsingTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Amount: ");
        double amount = sc.nextDouble();  
        
              
        
        // Bonus calculation
        double discount = (amount > 1000) ? (amount * 0.1) : 0;
		double finalAmount = (amount - discount);
        
        System.out.println("final Amount : " + finalAmount);
    }
}
