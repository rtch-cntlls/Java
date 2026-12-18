package Java.Array;
import java.util.Scanner;

public class Multidimensional {
    public static void main(String[] args) {
        // int [] [] num = {{1, 10, 20}, {20, 30}};

        // System.out.println(num[0][1]);
        // System.out.println(num[0].length);
        // System.out.println(num[1].length);


        // multiplication table using array, loop, if else, & switch
        Scanner scanner = new Scanner(System.in);

        int [] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        String [] operator = {"+", "*", "-", "/"};

        System.out.println("enter number");
        int number = scanner.nextInt();

        System.out.println("Choose operator [0 for addition], [1 for multiply], [2 for subtraction], [3 for division] ");
        int ope = scanner.nextInt();

        if (ope < 0 || ope >= operator.length) {
            System.out.println("Invalid operator choice");
        } else {
            for (int i = 0; i < num.length; i++) {
                switch (ope) {
                    case 0:
                        System.out.println(number + " " + operator[ope] + " " + num[i] + " = " + (number + num[i]));
                        break;
                    case 1:
                        System.out.println(number + " " + operator[ope] + " " + num[i] + " = " + (number * num[i]));
                        break;
                    case 2:
                        System.out.println(number + " " + operator[ope] + " " + num[i] + " = " + (number - num[i]));
                        break;
                    case 3:
                        System.out.println(number + " " + operator[ope] + " " + num[i] + " = " + ((double) number / num[i]));
                        break;
                }
            }
        }

        scanner.close();
        
    }
}
