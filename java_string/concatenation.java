public class concatenation {
    public static void main(String[] args) {
        String s = "Aditi ";
        String q = "Singh";
        String p = s+q;
        System.out.println(p);

        //Easy way of doing this 

        String s1 = "Aditi ";
        s1 += "Singh";
        System.out.println((s1));

        //With no. 
        String s2 = "What is your age ";
        s2+= "\n";
        s2+= 18;
        System.out.println(s2);

        //How does it evev work with string int float in same string 
        // CASE 1:--
        System.out.println("Hello"+10+20+"World");//in this the 10 and 20 will become strng because the addion is not to add its to append 

        //CASE 2:-- 
        System.out.println(10+20+"Hello"+"World");//Now it see it as additon then append 

        //CASE 3:--
        System.out.println(10+"Hello"+20+"World");

        //CASE 4:--
        System.out.println("Hello"+(10+20)+"World");//becasue () precenden is higher that why the soultion is is hellow 30 world 
    }
}
