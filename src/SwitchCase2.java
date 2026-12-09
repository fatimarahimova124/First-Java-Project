import java.util.Scanner;

public class SwitchCase2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Birinci ededi daxil edin:");
        double num1 = scanner.nextDouble();
        System.out.println("ikinci ededi daxil edin:");
        double num2 = scanner.nextDouble();
        System.out.println("Operator daxil edin:");
        char operator = scanner.next().charAt(0);

        switch (operator) {
            case '+': System.out.println(num1 + num2); break;
            case '-': System.out.println(num1 - num2); break;
            case '*': System.out.println(num1*num2); break;
            case'/':
                if (num2==0) {
                    System.out.println("Sifira bolmek olmur");
                } else {
                    System.out.println(num1/num2);
                } break;
            default:
                System.out.println("Yanlis melumat");
        }

    }
}
