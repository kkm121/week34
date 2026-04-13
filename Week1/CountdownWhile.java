import java.util.Scanner;

public class CountdownWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int counter = scanner.nextInt();
        while (counter >= 1) {
            System.out.println(counter);
            counter = counter - 1;
        }
        scanner.close();
    }
}
