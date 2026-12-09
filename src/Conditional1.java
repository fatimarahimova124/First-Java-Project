import java.util.Scanner;

public class Conditional1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Eded daxil edin:");
        double number = input.nextDouble();

        if (number>0) {
            System.out.println(number + " " + "musbet ededdir");
        } else if (number<0) {
            System.out.println(number + " " + "menfi ededdir");
        } else {
                System.out.println(number + " " + "sifirdir");
            }

        }


    }

