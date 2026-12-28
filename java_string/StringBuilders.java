
public class StringBuilders {
    public static void main(String[] args) {

        // Creating a StringBuilder with initial string
        StringBuilder sb = new StringBuilder("Hello World!!!");

        // length() gives the number of characters currently stored
        System.out.println("Initial Length: " + sb.length());

        // capacity() gives the total allocated character capacity
        System.out.println("Initial Capacity: " + sb.capacity());

        // append() adds new characters at the end
        sb.append("\nHow are all of you.");

        System.out.println("\nAfter append:");
        System.out.println(sb);

        // Check length and capacity after appending
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());

        // setCharAt() replaces a character at the given index
        // Time Complexity: O(1)
        sb.setCharAt(1, 'a');

        System.out.println("\nAfter setCharAt:");
        System.out.println(sb);

        // Converting StringBuilder into String
        String t = sb.toString();

        System.out.println("\nConverted String:");
        System.out.println(t);

        // Demonstrating ensureCapacity()
        sb.ensureCapacity(50);

        System.out.println("\nAfter ensureCapacity(50):");
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}
