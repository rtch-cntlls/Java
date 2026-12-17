package Day1.Array;

public class Array {
    public static void main(String[] args) {
        // String Array
        String [] txt = {"haha", "hehe", "huhu"};
        System.err.println(txt[1]);

        for (String all : txt) {
            System.out.println(all);
        }

        // Array with break
        int [] num = {10, 20, 30, 40, 50};

        for (int i = 0; i < num.length; i++) {
            if (num[i] == 40) {
                break;
            }
            System.out.println(num[i]);
        }
    }
}
