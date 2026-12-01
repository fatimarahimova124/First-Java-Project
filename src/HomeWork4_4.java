import java.util.Scanner;

public class HomeWork4_4 {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Mehsul daxil edin:");
        String product = input.nextLine();

        String xpath = String.format("a[contains(text(),'%s')]",product);
        System.out.println(xpath);

    }
}
