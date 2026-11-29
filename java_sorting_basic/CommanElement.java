import java.util.Arrays;

public class CommanElement {
    public static void main(String[] args) {
        int[] arr = {1,5,7,8,3,7,2,9,5};
        int[] brr= {11,2,4,13,7,16,8,14};
        Arrays.sort(arr);
        Arrays.sort(brr);
        int i = 0, j=0;
            while(i < arr.length && j < brr.length){
                if(arr[i]==arr[j]){
                    System.out.print(arr[i]+" ");
                    i++;
                    j++;
            } else if(arr[i]<brr[j]){
                i++;
            }else if(brr[j]<arr[i]){
                j++;
            }
        }
        
    }
}
