import java.util.Scanner;

public class QaTasks2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Muhiti daxil edin:");
        String env = scanner.nextLine().toLowerCase();

        String baseURL = switch (env) {
            case "dev" -> "https://dev.example.com";
            case "staging" -> "https://staging.example.com";
            case "prod" -> "https://example.com";
            default -> "Yanlis muhit";
        };
        System.out.println("Base URL: " + baseURL);

        if (env.equals("prod")) {
            System.out.println("Diqqet: Production muhitinde test!");
        }
    }
}
