import java.util.*;
public class intTostring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        //CASE 1:- By using empty string 
        String s = ""; //Empty string 
        s+= n;
        System.out.println(s);

        //CASE 2 :- By using built in funtion 
        String s1 = Integer.toString(n);
        System.out.println(s1);

        sc.close();
    }
}
