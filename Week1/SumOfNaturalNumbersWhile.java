import java.util.Scanner;

public class SumOfNaturalNumbersWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        if (number > 0) {
            int formulaSum = number * (number + 1) / 2;
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum = loopSum + counter;
                counter++;
            }
            System.out.println("Formula: " + formulaSum);
            System.out.println("Loop: " + loopSum);
        } else {
            System.out.println("Not a natural number");
        }
        scanner.close();
    }
}
