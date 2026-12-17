//This questiions is to calculate the palimdrome no. 
// no just numbe but also character that is in the string a string can be of number or character 

public class question_two {
    public static void main(String[] args) {
        int num = 121;
        int original = num;
        int reverse = 0;

        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (original == reverse) {
            System.out.println("palindrome no.");
        } else {
            System.out.println("This is not a plaindrome no.");
        }
    }
}
