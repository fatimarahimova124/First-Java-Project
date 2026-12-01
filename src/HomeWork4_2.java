import java.util.Scanner;

public class HomeWork4_2 {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Email daxil edin:");
        String email = input.nextLine();

       String result = email.matches("[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}")
       ? "Düzgün format"
       : "Yanlış format";
        System.out.println(result);



    }
}
