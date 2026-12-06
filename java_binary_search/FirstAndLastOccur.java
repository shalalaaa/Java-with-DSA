
import java.util.*;

public class FirstAndLastOccur {
    public static void main(String[] args) {

        int[] arr = {2, 5, 3, 9, 8, 1, 7, 3, 3, 7, 4, 3};
        int target = 3;

        int n = arr.length;

        // Sort the array because binary search requires a soreted array
        Arrays.sort(arr);
        //First Occurrences

        int low = 0;
        int high = n - 1;
        int first = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                // Target is on the right side.
                low = mid + 1;
            }
            else if (arr[mid] > target) {
                // Target is on the left side.
                high = mid - 1;
            }
            else {
                // Target found. Store its index.
                first = mid;

                // Continue searching on the left
                // to find the first occurrence.
                high = mid - 1;
            }
        }
        //Last Occurrences

        // Reset low and high for a new binary search.
        low = 0;
        high = n - 1;

        int last = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                // Target is on the right side.
                low = mid + 1;
            }
            else if (arr[mid] > target) {
                // Target is on the left side.
                high = mid - 1;
            }
            else {
                // Target found. Store its index.
                last = mid;

                // Continue searching on the right
                // to find the last occurrence.
                low = mid + 1;
            }
        }
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        System.out.println("First occurrence of " + target +
                           " is at index: " + first);

        System.out.println("Last occurrence of " + target +
                           " is at index: " + last);
    }
}
