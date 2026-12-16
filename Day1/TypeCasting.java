package Day1;

public class TypeCasting {
    public static void main(String[] args) {
        // Widening Casting
        int num = 10;
        double doubleNum = num; // Automatic casting: int to double

        System.out.println(num);
        System.out.println(doubleNum);


        // Narrowing Casting
        double myDouble = 9.78d;
        int myInt = (int) myDouble; // Manual casting: double to int

        System.out.println(myDouble);
        System.out.println(myInt);
    }
}
