//this is to see the vowles in string and it would calculate the no. of vowel in the string 
// thats why we've used count variable to write all the vowel no/.

public class question_one {
    public static void main(String[] args) {

        //my way (worst way)
        String s = "My name is Aditi Singh. What about you";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 97 || s.charAt(i) == 65) {
                count++;
            } else if (s.charAt(i) == 101 || s.charAt(i) == 69) {
                count++;
            } else if (s.charAt(i) == 105 || s.charAt(i) == 73) {
                count++;
            } else if (s.charAt(i) == 111 || s.charAt(i) == 79) {
                count++;
            } else if (s.charAt(i) == 117 || s.charAt(i) == 85) {
                count++;
            }
        }

        System.out.println(count);
    }
}
//            BEST WAY TO SOLVE THIS PROBLEM

// for (int i = 0; i < s.length(); i++) {
//             char ch = Character.toLowerCase(s.charAt(i));

//             if (ch == 'a' || ch == 'e' || ch == 'i' ||
//                 ch == 'o' || ch == 'u') {
//                 count++;
//             }
//         }

//         System.out.println(count);
//     }
