public class stringTriangle {
    public static void main(String[] args) {
        String s = "aditi";
        int n = s.length();
        for(int i = 0; i<n; i++){
            for(int j = i+1; j<=n; j++){
                System.out.print(s.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}

// a ad adi adit aditi 
// d di dit diti 
// i it iti 
// t ti 
// i 

//OR THIS WAY TOO 
// for(int i = 0; i<n; i++){
//             for(int j = i; j<=n; j++){
//                 System.out.print(s.substring(i,j+1)+" ");
//             }
//             System.out.println();
//         }