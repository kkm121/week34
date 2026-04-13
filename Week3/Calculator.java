import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double first = scanner.nextDouble();
        double second = scanner.nextDouble();
        String op = scanner.next();
        double result = 0.0;
        boolean valid = true;
        switch (op) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                result = first / second;
                break;
            default:
                valid = false;
                System.out.println("Invalid Operator");
        }
        if (valid) {
            System.out.println(result);
        }
        scanner.close();
    }
}
