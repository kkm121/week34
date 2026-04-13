import java.util.Scanner;

public class MarksAndGrade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int physics = scanner.nextInt();
        int chemistry = scanner.nextInt();
        int maths = scanner.nextInt();
        int total = physics + chemistry + maths;
        double percentage = (total / 300.0) * 100.0;
        String grade = "";
        String remarks = "";
        if (percentage >= 90) {
            grade = "A";
            remarks = "Excellent";
        } else if (percentage >= 80) {
            grade = "B";
            remarks = "Very Good";
        } else if (percentage >= 70) {
            grade = "C";
            remarks = "Good";
        } else if (percentage >= 60) {
            grade = "D";
            remarks = "Satisfactory";
        } else {
            grade = "F";
            remarks = "Fail";
        }
        System.out.println("Average Mark: " + percentage);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
        scanner.close();
    }
}
