package December16;

import java.util.Scanner;

public class Task129 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        int secret = 37;
        int num = 0;
        int say = 0;

        while (num != secret) {
            System.out.println("Gizli ededi daxil edin:");
            num = input.nextInt();
            say++;

            if (num > secret) {
                System.out.println("Boyukdur");
            } else if (num < secret) {
                System.out.println("Kicikdir");
            } else {
                    System.out.println("Duzgundur");
                }

            System.out.println("Cehd sayi: " + say);

            }


        }
    }

