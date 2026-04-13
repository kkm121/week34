import java.util.Scanner;

public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0.0;
        while (true) {
            double input = scanner.nextDouble();
            if (input <= 0.0) {
                break;
            }
            total = total + input;
        }
        System.out.println(total);
        scanner.close();
    }
}
