
import java.util.*;

public class anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        boolean isAnagram = true;

        if(arr1.length != arr2.length) {
            isAnagram = false;
        } else {
            for(int i = 0; i < arr1.length; i++) {
                if(arr1[i] != arr2[i]) {
                    isAnagram = false;
                    break;
                }
            }
        }

        if(isAnagram) {
            System.out.println("This is an anagram");
        } else {
            System.out.println("Not an anagram");
        }

        sc.close();
    }
}
