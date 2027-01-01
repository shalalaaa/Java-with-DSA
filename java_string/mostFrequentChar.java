public class mostFrequentChar {
    public static void main(String[] args) {
        String s = "Character";
        int n = s.length();

        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';
            freq[idx]++;
        }

        int maxFreq = 0;
        char ans = 'a';

        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                ans = (char)(i + 'a');
            }
        }

        System.out.println("Most frequent character: " + ans);
        System.out.println("Frequency: " + maxFreq);
    }
}


// import java.util.*;

// public class mostFrequentChar {
//     public static void main(String[] args) {
//         String s = "Character";
//         int n = s.length();

//         int maxFreq = -1;
//         char ans = ' ';

//         char[] arr = s.toCharArray();
//         Arrays.sort(arr);

//         int i = 0;
//         int j = 0;

//         while (j < n) {
//             if (arr[i] == arr[j]) {
//                 j++;
//             } else {
//                 int freq = j - i;

//                 if (freq > maxFreq) {
//                     maxFreq = freq;
//                     ans = arr[i];
//                 }

//                 i = j;
//             }
//         }

//         int freq = j - i;

//         if (freq > maxFreq) {
//             maxFreq = freq;
//             ans = arr[i];
//         }

//         System.out.println("Most frequent character: " + ans);
//         System.out.println("Frequency: " + maxFreq);
//     }
// }


