public class ReverseStringBuilder {
    public static void main(String[] args) {
        String s = "Devesh";
        StringBuilder sb = new StringBuilder(s);
        sb.append("Singh");
        System.out.println(sb); 
        int i = 0; 
        int j = sb.length()-1;
        while(i<j){
            char temp1 = sb.charAt(i);
            char temp2 = sb.charAt(j);

            sb.setCharAt(i,temp2);
            sb.setCharAt(j,temp1);
            i++;
            j--;
        }
        System.out.println(sb);


        //OR THIS IS THE BUILT IN FUNCTION
        StringBuilder sb1 = new StringBuilder("Raghav Garg");
        sb1.reverse();
        System.out.println(sb1);
        sb.deleteCharAt(1); // This is a costly process because all of the char in string would slide toward one place left fo this is O(n)
        System.out.println(sb);
    }
}
