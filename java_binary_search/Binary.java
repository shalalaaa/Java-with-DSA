import java.util.*;
public class Binary {
    public static void main(String[] args) {
        int[] arr = {2,4,8,5,9,1,6,3,7};
        int target = 3;

        Arrays.sort(arr);//After sorting array it would be easy to find the target element.

        int n = arr.length;
        int low = 0;//Sarting index of array
        int high = n-1;//Ending index of array 
        boolean found = false;

        while(low <= high){//This means when low becomes greater than hig it means the target doesn't exist in the array
            int mid = low + (high - low) / 2;
            if(arr[mid]==target){
                System.out.println("This is target: "+ mid);
                found = true;
                break;

            }else if (arr[mid]<target){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        if (!found) {
            System.out.println("This element doesn't exist in array");
        }
    }
}
