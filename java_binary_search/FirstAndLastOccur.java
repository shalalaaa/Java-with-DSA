import java.util.*;
public class FirstAndLastOccur {
    public static void main(String[] args) {
        int[] arr = {2,5,3,9,8,1,7,3,3,7,4,3};
        int target = 3;
        int n = arr.length;
        Arrays.sort(arr);
        int low = 0, high = n-1;
        int index = -1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]<target) low = mid +1;
            else if(arr[mid]>target) high = mid-1;
            else { //arr[mid]== target
                index = mid;
                low = mid + 1;
            }
        }
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.println("First occurrence of " + target + " is at index: " + index);
    }    
}


