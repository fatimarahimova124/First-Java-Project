import java.util.Scanner;

public class Conditional3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Birinci ededi daxil edin:");
        int num1 = scanner.nextInt();
        System.out.println("Ikinci ededi daxil edin:");
        int num2 = scanner.nextInt();
        System.out.println("Ucuncu ededi daxil edin:");
        int num3 = scanner.nextInt();

        if (num1>num2 && num1>num3) {
            System.out.println("En boyuk eded: " + num1);
        } else if (num2>num1 && num2>num3) {
            System.out.println("En boyuk eded: " + num2);
        } else {
            System.out.println("En boyuk eded: " + num3);
        }
    }
}
