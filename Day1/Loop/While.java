package Day1.Loop;
import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter number");
        int i = scanner.nextInt();
        boolean allowed = i >= 11;

        while (i < 11) {
            System.out.println("Not Allowed");
            i++;
        }

        while (allowed) {
            System.out.println("Allowed");
            allowed = false;
        }
        scanner.close();
    }
}
