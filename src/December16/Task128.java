package December16;

import java.util.Scanner;

public class Task128 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("N daxil edin:");
        int num = input.nextInt();

        int a = 1;
        int b = 0;

        for (int i = 1; i<=num; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }

    }
}
