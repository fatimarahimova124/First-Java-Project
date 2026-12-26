package Class;

public class LoginForm {
    private String email;
    private String password;

    LoginForm(String email, String password) {
        this.email = email;
        this.password = password;
    }

    String validate() {
        if (email == null || email.isEmpty()) {
            return "Email bos ola bilmez";
        }

        if (!email.contains("@") || !email.contains("com")) {
            return "Email formati yanlisdir";
        }


        if (password == null || password.length() >= 8) {
            return "Sifrede en azi 8 simvol olmalidir";
        }
        return "OK";
    }

    public static void main(String[] args) {

        LoginForm user1 = new LoginForm("", "123456");
        LoginForm user2 = new LoginForm("qerenfil989.gmail.com", "123456");
        LoginForm user3 = new LoginForm("lale@gmail.com", "123");
        LoginForm user4 = new LoginForm("jafar@gmail.com", "12345678");

        System.out.println("User 1: " + user1.validate());
        System.out.println("User 2: " + user2.validate());
        System.out.println("User 3: " + user3.validate());
        System.out.println("User 4: " + user4.validate());
    }
}