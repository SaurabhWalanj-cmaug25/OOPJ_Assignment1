import java.util.Scanner;

public class ExamAttendance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Num of total classes : ");
        int totalClasses = input.nextInt();

        System.out.print("Enter classes attended: ");
        int attendedClasses = input.nextInt();

        float attendancePercentage = (attendedClasses * 100.0) / totalClasses;

        if (attendancePercentage >= 75) {
            System.out.println(" allowed to sit for the exam.");
        } else {
            System.out.println(" not allowed to sit for the exam.");
        }
    }
}
