import java.util.*;
public class input_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();//This would print whole input that is given
        System.out.println(a);

        String b = sc.next();//This would print elements till space, when space would come it would stop . So this would print one word only 
        System.out.println(b);

        sc.close();
    }
}
