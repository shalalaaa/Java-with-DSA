public class subStringOfString {
    public static void main(String[] args) {
        String s = "jaishankar";

        //CASE 1 :- This way is use for printing evrything after the given index 

        System.out.println(s.substring(0)); //jaishankar
        System.out.println(s.substring(3)); //shankar
        System.out.println(s.substring(7)); //kar

        //CASE 2 :- This is to print the selected part of string 

        System.out.println(s.substring(1,5));//this would print 1 to 4

}
}

//HOMEWORK BY SIR :- 
// public class Substring {
//     public static void main(String[] args) {

//         String s = "gopi";

//         for (int i = 0; i < s.length(); i++) {
//             for (int j = i + 1; j <= s.length(); j++) {

//                 System.out.println(s.substring(i, j));

//             }
//         }
//     }
// }