public class string_built_in {
    public static void main(String[] args) {

        String a = "Aditi Singh";

        System.out.println(a.charAt(4));
        System.out.println(a.length());
        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());
        System.out.println(a.contains("Singh"));
        System.out.println(a.substring(0, 5));
        System.out.println(a.indexOf('i'));
        System.out.println(a.replace('i', 'o'));
    }
}