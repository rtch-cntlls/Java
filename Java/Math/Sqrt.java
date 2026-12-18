package Java.Math;
import java.util.Scanner;

public class Sqrt {
    public static void main(String[] args) {
        //built in sqrt method
        int num = 100;
        System.out.println(Math.sqrt(num));

        //Sqrt method with user input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number");
        int number = scanner.nextInt();

        System.out.println(Math.sqrt(number));
        scanner.close();
        
    }
}
