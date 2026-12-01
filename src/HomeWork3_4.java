public class HomeWork3_4 {
    static void main(String[] args) {

        String[][] loginInfo = {{"test@gmail.com", "123456"},
        {"test@gmail.com", "wrongPassword"}, {"", "123456"}};
        System.out.printf("Email: %s, Password: %s%n", loginInfo[1][0],loginInfo[1][1]);


    }
}
