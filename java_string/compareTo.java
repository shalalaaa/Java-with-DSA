public class compareTo {
    public static void main(String[] args) {
        String a = "Cutiee";
        String b = "Pie";

        System.out.println(a.compareTo(b));


        //this to see if they're equals too or nit. 
        String s3= "Raghav";
        String s4= "Raghav";
        System.out.println(s3==s4);//true

        String s1= "Raghav";
        String s2= new String("Raghav");
        System.out.println(s1.charAt(3)==s2.charAt(3)); //true(individula char comparing in strings )
        System.out.println(s1==s2); //flase(comaprision of string address)
        System.out.println(s1.equals(s2));//true
        //becasue this is comparing there location int he memory when we are comparing strings 
        //but they are comapring the char in the string individually so this is true 
    }
} 