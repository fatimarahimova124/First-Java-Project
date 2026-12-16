package December16;

public class Task138 {
    public static void main(String[] args) {
        String[] emails = {
                "test@gmail.com",
                "ali123@gmail.com",
                "QAgmail.com",
                "testgmail",
                "user@mail.ru"
        };
        int count = 0;

        for (String email: emails) {
            if (!email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {

                System.out.println("Yanlis email:" + email);
                count++;
            }
        }
        System.out.println("Yanlis email sayi: " + count);
    }
}
