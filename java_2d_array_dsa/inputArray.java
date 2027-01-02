import java.util.*;
public class inputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] arr = new int[row][col];
        for(int i =0; i<row; i++){
            for(int j=0; j<col; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        for(int i =0; i<row; i++){
            for(int j=0; j<col; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
;    }
}

// int[][] arr = {
//             {0,2,4,5,2},
//             {9,4,6,5,7},
//             {3,5,6,7,8},
//             {3,6,8,1,3}
//         };

//         for(int i = 0; i < arr.length; i++){
//             for(int j = 0; j < arr[i].length; j++){
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }