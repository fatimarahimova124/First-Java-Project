public class HomeWork4_3 {
    static void main(String[] args) {

        String name = "Level";
        String reverse = new StringBuilder("Level").reverse().toString();
        System.out.println(reverse);
        boolean result = reverse.equalsIgnoreCase(name);
        System.out.println(result);
    }
}
