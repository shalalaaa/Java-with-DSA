
import java.util.*;

public class convertString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double d = sc.nextDouble();

        // Int to String
        String s = "" + n;
        System.out.println(s);

        // Count characters in a String
        String s1 = "I love blender 3d. What is your favorite software";
        System.out.println(s1.length());

        // Double to String
        String s2 = "" + d;
        System.out.println(s2);

        // String to Integer
        String s4 = "758744838";
        int a = Integer.parseInt(s4);
        System.out.println(a + 30);

        // String to Character Array
        String s5 = "Cutiee Pie";
        char[] arr = s5.toCharArray();

        for (char ch : arr) {
            System.out.print(ch);
        }

        sc.close();
    }
}
