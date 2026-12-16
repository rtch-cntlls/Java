package Day1.If_Else;

public class Ternary {
    public static void main(String[] args) {
        int time =  20;

        System.out.println((time < 21) ? "Good Day" : "Good Evening");


        //nested 
        int num = 22;
        String message = (num < 20) ? "Good morning."
                    : (num < 28) ? "Good afternoon."
                    : "Good evening.";
        System.out.println(message);
    }
}
