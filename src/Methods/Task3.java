package Methods;

public class Task3 {

    public static String reverse(String s) {
        String result = "";

        for (int i = s.length() - 1; i>=0; i--) {
            result += s.charAt(i);
        }
            return result;
    }

    public static boolean isPalindrome(String s) {
        return s.equalsIgnoreCase(reverse(s));
    }
    public static void main(String[] args) {
        System.out.println(reverse("Level"));
        System.out.println(isPalindrome("Level"));
        System.out.println(isPalindrome("Salam"));
    }
}
