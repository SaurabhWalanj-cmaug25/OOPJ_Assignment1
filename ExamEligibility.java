import java.util.Scanner;

public class ExamEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Classes held: ");
        int totalClasses = sc.nextInt();

        System.out.print("Classes attended: ");
        int attendedClasses = sc.nextInt();

        System.out.print("Medical cause (Y/N): ");
        char medical = sc.next().charAt(0);

        double attendancePercentage = (attendedClasses * 100.0) / totalClasses;

        if (attendancePercentage >= 75 || medical == 'Y' || medical == 'y') {
            System.out.println("Student is allowed to sit for the exam.");
        } else {
            System.out.println("Student is not allowed to sit for the exam.");
        }
    }
}
