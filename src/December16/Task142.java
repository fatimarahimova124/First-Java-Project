package December16;

public class Task142 {
    public static void main(String[] args) {
        int[] responses = {500, 502, 503, 503};
        int maxRetries = 3;

        for (int i = 0; i <= maxRetries; i++) {
            System.out.println("Cehd " + (i+1) + ": " + responses[i]);

            if (responses[i] == 200) {
                System.out.println("Ugurludur");
                break;
            }
            if (i == maxRetries) {
                System.out.println("Butun cehdler ugursuzdur");
            }
        }
    }
}
