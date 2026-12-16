package December16;

import java.util.Scanner;

public class Task131 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("N ededini daxil edin:");
        int num = input.nextInt();

        for (int i = num; i>=1; i--) {
            for (int j = 1; j<=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
