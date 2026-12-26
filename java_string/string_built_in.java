public class string_built_in {
    public static void main(String[] args) {

        String a = "Getou Suguru";

        System.out.println(a.charAt(4)); //Return Character at index 4
        System.out.println(a.length());  //Return the length of string
        System.out.println(a.toUpperCase()); //Change whole string to upper case 
        System.out.println(a.toLowerCase()); //Change whole string to lower case
        System.out.println(a.contains("Suguru")); //This would show if string contain the substring That is suguru  in this case.
        System.out.println(a.substring(0, 5));
        System.out.println(a.indexOf('u')); //This would give index of character of u. Becasue string is also a charracter array 
        System.out.println(a.lastIndexOf('u'));  // This would give the last index of char that is in the funtion. if the character is repeting multiple time in the sting 
        System.out.println(a.replace('u', 'o')); //Now String would be Getoo Sogoro
        System.out.println(a.startsWith("Gay"));  //Explainable
        System.out.println(a.endsWith("guru")); //Explainable
    }
}

        // String a = "Getou Suguru";
        // a.toUpperCase();
        // System.out.println(a);
        // Output:- Getou Suguru  because of imutablity of string and other reason too.

        // CORRECT WAY 
        // // String a = "Getou Suguru";
        // // a = a.toUpperCase();
        // // System.out.println(a);

        // OR 
        // // System.out.println(s.toUpperCase(a));
