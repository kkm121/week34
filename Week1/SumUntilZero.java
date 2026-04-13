import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0.0;
        double input = scanner.nextDouble();
        while (input != 0.0) {
            total = total + input;
            input = scanner.nextDouble();
        }
        System.out.println(total);
        scanner.close();
    }
}
