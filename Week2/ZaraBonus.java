import java.util.Scanner;

public class ZaraBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double salary = scanner.nextDouble();
        int years = scanner.nextInt();
        double bonus = 0.0;
        if (years > 5) {
            bonus = salary * 0.05;
        }
        System.out.println(bonus);
        scanner.close();
    }
}
