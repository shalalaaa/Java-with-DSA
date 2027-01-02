//import java.util.*;
public class rowMaxSum {
    public static void main(String[] args) {
        int[][] arr = {
            {0,2,4,5,2},
            {9,4,6,5,7},
            {3,5,6,7,8},
            {3,6,8,1,3}};

        int maxSum = Integer.MIN_VALUE;
        int rowNo = -1;
        for(int i =0; i<arr.length; i++){
            int sum =0;
            for(int j=0; j<arr[0].length; j++){
                sum+=arr[i][j];
            }
            if(sum >maxSum){
                maxSum =sum;
                rowNo = i;
            }
            maxSum = Math.max(maxSum, sum);
        }
        System.out.println(rowNo+" "+maxSum);

    }
}
