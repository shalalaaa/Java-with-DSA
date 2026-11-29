
import java.util.*;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = {2, 4, 5, 6, 8, 1, 7};
        int target = 11;
        int n = arr.length;

        Arrays.sort(arr);//time complexity = nlogn, space complecity of this funcion is = n.

        int i = 0, j = n - 1;

        while (i < j) { //time complexity = n

            int sum = arr[i] + arr[j];

            if (sum == target) {
                System.out.println(arr[i] + " " + arr[j]);
                i++;
                j--;
            }
            else if (sum > target) {
                j--;
            }
            else {
                i++;
            }
        }
    }
}
