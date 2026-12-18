package Java.Method;
import java.util.Scanner;

public class Overload {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose input type: 1 for int, 2 for double");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.println("Enter number 1");
            int x = scanner.nextInt();
            System.out.println("Enter number 2");
            int y = scanner.nextInt();

            int result = plusMethodInt(x, y);
            System.out.println("The result " + result);
        } else if (choice == 2) {
            System.out.println("Enter number 1");
            double x = scanner.nextDouble();
            System.out.println("Enter number 2");
            double y = scanner.nextDouble();

            double result = plusMethoddouble(x, y);
            System.out.println("The result " + result);
        } else {
            System.out.println("Invalid choice");
        }

        scanner.close();
    }
    

    static double plusMethoddouble(double x, double y) {
        return x + y;
    }

    static int plusMethodInt(int x, int y) {
        return x + y;
    }

}
