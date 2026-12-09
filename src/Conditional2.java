import java.util.Scanner;

public class Conditional2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Bal daxil edin:");
        int score = input.nextInt();

        if (score>=91 && score<=100) {
            System.out.println("Qiymet:" + "A");
        } else if (score>=81 && score<=90) {
            System.out.println("Qiymet:" + "B");
        } else if (score>=71 && score<=80){
            System.out.println("Qiymet:" + "C");
        } else if (score>=61 && score<=70) {
            System.out.println("Qiymet:" + "D");
        } else if (score>=51 && score<=60) {
            System.out.println("Qiymet:" + "E");
        } else if (score>=0 && score<=50) {
            System.out.println("Qiymet:" + "F");
        } else if (score>100 || score<0) {
            System.out.println("Yanlis bal");
        }


    }
}
