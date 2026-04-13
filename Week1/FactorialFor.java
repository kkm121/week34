import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        if (number > 0) {
            int result = 1;
            for (int i = 1; i <= number; i++) {
                result = result * i;
            }
            System.out.println(result);
        }
        scanner.close();
    }
}
