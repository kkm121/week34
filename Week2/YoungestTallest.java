import java.util.Scanner;

public class YoungestTallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ageAmar = scanner.nextInt();
        double heightAmar = scanner.nextDouble();
        int ageAkbar = scanner.nextInt();
        double heightAkbar = scanner.nextDouble();
        int ageAnthony = scanner.nextInt();
        double heightAnthony = scanner.nextDouble();
        
        int youngestAge = ageAmar;
        if (ageAkbar < youngestAge) youngestAge = ageAkbar;
        if (ageAnthony < youngestAge) youngestAge = ageAnthony;
        System.out.println("Youngest age: " + youngestAge);
        
        double tallestHeight = heightAmar;
        if (heightAkbar > tallestHeight) tallestHeight = heightAkbar;
        if (heightAnthony > tallestHeight) tallestHeight = heightAnthony;
        System.out.println("Tallest height: " + tallestHeight);
        
        scanner.close();
    }
}
