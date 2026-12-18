package Methods;

public class Task7 {
    public static boolean hasUpperCase(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {
            if (Character.isUpperCase(pwd.charAt(i))) {
                return true;
            }

        }
        return false;
    }

    public static boolean hasLowerCase(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {
            if (Character.isLowerCase(pwd.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public  static boolean hasDigit(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {
            if (Character.isDigit(pwd.charAt(i))) {
                return true;
            }
        }
                return false;
    }

    public static boolean isStrongPassword(String pwd) {
        return pwd.length() >= 8
        && hasLowerCase(pwd)
        && hasUpperCase(pwd)
        && hasDigit(pwd);
    }

    public static void main(String[] args) {
        System.out.println(isStrongPassword("Fatima234"));
        System.out.println(hasDigit("fatima!"));
        System.out.println(hasLowerCase("fatima637"));
        System.out.println(hasUpperCase("fatima234"));
    }
}