import java.util.Scanner;

public class SumOfNaturalNumbersFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        if (number > 0) {
            int formulaSum = number * (number + 1) / 2;
            int loopSum = 0;
            for (int i = 1; i <= number; i++) {
                loopSum = loopSum + i;
            }
            System.out.println("Formula: " + formulaSum);
            System.out.println("Loop: " + loopSum);
        } else {
            System.out.println("Not a natural number");
        }
        scanner.close();
    }
}
