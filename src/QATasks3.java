import java.util.Scanner;

public class QATasks3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Adinizi daxil edin:");
        String name = scanner.nextLine();

        System.out.println("Yasinizi daxil edin:");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Sifrenizi daxil edin:");
        String password = scanner.nextLine();

        System.out.println("Sifrenizi tekrar daxil edin:");
        String password2 = scanner.nextLine();

        if(name.isBlank()) {
            System.out.println("Xeta: Ad bos olmamalidir");
        } else if (age < 18 || age > 65) {
            System.out.println("Xeta: Yas 18-65 arasi olmalidir");}
        else if (password.length() < 8) {
            System.out.println("Xeta: Sifre en azi 8 simvol olmalidir");}
        else if (!password.equals(password2)) {
            System.out.println("Xeta: Sifre tekrari ile eyni olmalidir");}
        else {
            System.out.println("Qeydiyyat ugurludur");

        }

    }
}
