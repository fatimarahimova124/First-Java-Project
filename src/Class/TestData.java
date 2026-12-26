package Class;

public class TestData {

    static String randomEmail(int n) {
        return "testuser" + n + "@test.com";
    }

    public static void main(String[] args) {

        System.out.println("Base URL: " + Config.BASE_URL);
        System.out.println("Timeout: " + Config.TIMEOUT);
        System.out.println("Admin Email: " + Config.ADMIN_EMAIL);

        System.out.println(TestData.randomEmail(1));
        System.out.println(TestData.randomEmail(2));
        System.out.println(TestData.randomEmail(15));
        System.out.println(TestData.randomEmail(25));
    }
}