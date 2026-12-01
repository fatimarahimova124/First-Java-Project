import java.util.Scanner;

public class HomeWork3_2 {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String[] cities = new String[3];

        System.out.println("First city:");
        cities[0] = input.nextLine();

        System.out.println("Second city:");
        cities[1] = input.nextLine();

        System.out.println("Third city:");
        cities[2] = input.nextLine();

        System.out.println(String.join(",", cities));

    }
}
