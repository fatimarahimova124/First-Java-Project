package December16;

public class Task140 {
    public static void main(String[] args) {
        String[] actualMenu = {"Home", "About", "Contact", "Login"};
        String [] expectedMenu = {"Home", "Products", "Contact", "Register"};

        for (int i = 0; i < expectedMenu.length; i++) {
            if (!expectedMenu[i].equals(actualMenu[i])) {
                System.out.println("Ferqlidir! Index: " + i);
                System.out.println("Gozlenilen: " + expectedMenu[i]);
                System.out.println("Faktiki: " + actualMenu[i]);
            }
        }
    }
}
