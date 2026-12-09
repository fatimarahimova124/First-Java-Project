import java.util.Scanner;

public class QATasks1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Status kodunu daxil edin:");
        int statusCode = scanner.nextInt();

        String status = switch (statusCode) {
            case 200 -> "Ok";
            case 201 -> "Created";
            case 204 -> "No content";
            case 400 -> "Bad request";
            case 401 -> "Unauthorized";
            case 403 -> "Forbidden";
            case 404 -> "Not found";
            case 500 -> "Internal server error";
            default -> "Yanlis status kod";
        };
        System.out.println(statusCode + " " + status);
    }
}
