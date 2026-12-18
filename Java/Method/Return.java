package Java.Method;

public class Return {
    static void printSum(int a, int b) {
        System.out.println("Printed from void: " + (a + b));
    }

    // 2. static int: Calculates the sum and hands it back
    static int calculateSum(int a, int b) {
        return a + b; // Must return an integer
    }

    public static void main(String[] args) {
        // Calling static void: You just run it
        printSum(5, 3); 
        // int x = printSum(5, 3); // ERROR: Cannot store void in a variable

        // Calling static int: You can save and reuse the result
        int result = calculateSum(5, 3); 
        System.out.println("Returned from int: " + (result * 2)); // Outputs 16
    }
}
