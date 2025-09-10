import java.util.Scanner;

class BonusTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Salary: ");
        double sal = sc.nextDouble();  
        
        System.out.println("Enter Years of Service: ");
        int year = sc.nextInt();        
        
        // Bonus calculation
        double bonus = (year > 5) ? (sal * 0.05) : 0;
        
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary (with Bonus): " + (sal + bonus));
    }
}
