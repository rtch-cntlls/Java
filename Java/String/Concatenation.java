package Java.String;

public class Concatenation {
    public static void main(String[] args) {
        String name = "John";
        int age = 25;
        System.out.println("My name is " + name + " and I am " + age + " years old.");

        // concat() Method
        String firstName = "John ";
        String lastName = "Doe";
        System.out.println(firstName.concat(lastName));

        String a = "Java ";
        String b = "is a ";
        String c = "Programming langauge";

        String result = a.concat(b).concat(c);
        System.out.println(result);
    }
}
