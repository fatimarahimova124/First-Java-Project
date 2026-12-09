import java.util.Scanner;

public class Conditional5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Yasinizi daxil edin:");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Biletinizi daxil edin:");
        String ticket = scanner.nextLine();
        double mainPrice = 20;

        if (ticket.equalsIgnoreCase("VIP")) {
            System.out.println(mainPrice = mainPrice*2);
        } else if (ticket.equalsIgnoreCase("Standart")) {
            System.out.println(mainPrice);
        } else {
            System.out.println("Yanlis melumat");}

        if (age<18) {
            System.out.println(mainPrice = mainPrice*0.5);
        }
        System.out.println("Biletin qiymeti:" + mainPrice + " AZN");


        }


    }

