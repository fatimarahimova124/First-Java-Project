package Loop;
import java.util.Scanner;

        public class BankTask {
            public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);

                double balance = 500;
                String[] history = new String[10];
                int count = 0;
                int choice;

                do {
                    System.out.println("\n=== ATM ===");
                    System.out.println("1. Balansi goster");
                    System.out.println("2. Pul yatir");
                    System.out.println("3. Pul cix");
                    System.out.println("4. Emeliyyat tarixcesi");
                    System.out.println("0. Cixis");
                    System.out.print("Seciminizi daxil edin: ");

                    choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            System.out.println("Balans: " + balance + " AZN");
                            break;

                        case 2:
                            if (count == 10) {
                                System.out.println("Limit doldu");
                                break;
                            }

                            System.out.print("Yatirilacaq mebleg: ");
                            double deposit = sc.nextDouble();

                            if (deposit <= 0) {
                                System.out.println("Yanlis mebleg");
                            } else {
                                balance = balance + deposit;

                                history[count] = "+" + deposit;
                                count++;

                                System.out.println("Pul ugurla yatirildi");
                            }
                            break;

                        case 3:
                            if (count == 10) {
                                System.out.println("Limit doldu");
                                break;
                            }

                            System.out.print("Cixarilacaq mebleg: ");
                            double withdraw = sc.nextDouble();

                            if (withdraw <= 0) {
                                System.out.println("Yanlis mebleg");
                            } else if (withdraw > balance) {
                                System.out.println("Balans kifayet deyil");
                            } else if (withdraw % 10 != 0) {
                                System.out.println("Mebleg 10-a bolunmelidir");
                            } else {
                                balance = balance - withdraw;

                                history[count] = "-" + withdraw;
                                count++;

                                System.out.println("Pul ugurla cixarildi");
                            }
                            break;

                        case 4:
                            System.out.println("=== Emeliyyat tarixcesi ===");

                            if (count == 0) {
                                System.out.println("Tarixce bosdur");
                            } else {
                                for (int i = 0; i < count; i++) {
                                    System.out.println(history[i]);
                                }
                            }
                            break;

                        case 0:
                            System.out.println("Bankomatdan istifade etdiyiniz ucun tesekkurler!");
                            break;

                        default:
                            System.out.println("Yanlis secim");
                    }

                } while (choice != 0);

                sc.close();
            }
        }
