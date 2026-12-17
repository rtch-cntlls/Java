package Day1.Loop;

public class For {
    public static void main(String[] args) {
        // even numbers
        for (int i = 0; i < 5; i = i + 3) {
            System.out.println(i);
        }

        //nested 
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }

        // for each
        int [] number = {10 , 10 , 20 , 40};
        for (int num : number) {
            System.out.println(num);
        }

        // pyramid
        for (int i = 1; i <= 5; i++) {
            for (int space = 1; space <= 5 - i; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= i * 2 - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
