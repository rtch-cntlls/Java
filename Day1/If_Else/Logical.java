package Day1.If_Else;

public class Logical {
    public static void main(String[] args) {
        //AND (&&)
        int a = 200;
        int b = 33;
        int c = 500;

        if (a > b && c > a) {
            System.out.println("Both conditions are true");
        }

        //OR (||)
        int x = 200;
        int y = 33;
        int z = 500;

        if (x > y || x > z) {
            System.out.println("At least one condition is true");
        }
        
        // NOT (!)
        if (!(a < b)) {
            System.out.println("b is NOT greater than a");
        }
    }
}
