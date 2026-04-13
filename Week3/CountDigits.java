import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int count = 0;
        if (number == 0) {
            count = 1;
        } else {
            int temp = number;
            while (temp != 0) {
                temp = temp / 10;
                count++;
            }
        }
        System.out.println(count);
        scanner.close();
    }
}
