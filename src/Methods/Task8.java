package Methods;

public class Task8 {
    public static int extractNumber(String text) {
        String[] words = text.split(" ");

        for (int i = words.length - 1; i>=0; i--) {
            if (words[i].matches("\\d+")) {
                return Integer.parseInt(words[i]);
            }
        }
                return -1;

    }
    public static void main(String[] args) {
        System.out.println(extractNumber("Showing 1-10 of 250 results"));
    }
}
