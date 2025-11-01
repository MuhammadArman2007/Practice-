import java.util.Scanner;

public class FunctionsMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        String greet = greeting(name);
        System.out.println(greet);
    }

    static String greeting(String name) {
        String d = "how are you " + name;
        return d;
    }

}
