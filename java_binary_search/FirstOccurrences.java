
import java.util.*;

public class FirstOccurrences {

    public static void main(String[] args) {

        int[] arr = {2, 5, 9, 8, 1, 7, 3, 3, 7, 4, 3};
        int target = 3;
        int n = arr.length;

        Arrays.sort(arr);

        int low = 0, high = n - 1;
        int index = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } 
            else if (arr[mid] > target) {
                high = mid - 1;
            } 
            else if (arr[mid] == target) {
                index = mid;
                high = mid - 1;
            }
        }

        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.println("First occurrence of " + target + " is at index: " + index);
    }
}

// ANOTHER WAY THIS IS FOR EVERY SINGLE TEST CASE SOLUTION, NOT IN TERMS OF TIME COMPLEXITY BUT IT SATISFY EVERY SINGLE TEST CASE.

// while (low <= high) {
//     int mid = low + (high - low) / 2;

//     if (arr[mid] >= k) {
//         if (arr[mid] == k) {
//             index = mid;
//         }
//         high = mid - 1;
//     } else {
//         low = mid + 1;
//     }
// }
