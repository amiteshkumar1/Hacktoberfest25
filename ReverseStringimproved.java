public class ReverseString {

    // Method 1: Reverse using manual loop with StringBuilder
    public static String reverseManually(String str) {
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }

    // Method 2: Reverse using built-in StringBuilder method
    public static String reverseUsingStringBuilder(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static void main(String[] args) {
        String originalString = "Hello Java";

        String reversedManual = reverseManually(originalString);
        String reversedBuilder = reverseUsingStringBuilder(originalString);

        System.out.println("Original String: " + originalString);
        System.out.println("Reversed String (Manual): " + reversedManual);
        System.out.println("Reversed String (StringBuilder): " + reversedBuilder);
    }
}
