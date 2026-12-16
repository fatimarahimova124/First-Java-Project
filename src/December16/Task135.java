package December16;

public class Task135 {
    public static void main(String[] args) {

        String cumle = "Her kes dersde istirak edir";
        String[] sozler = cumle.split(" ");

        int say = 0;
        String EnUzunSoz = "";

        for (String soz: sozler) {
            say++;

            System.out.println(soz +  " : " + soz.length());

            if (soz.length() > EnUzunSoz.length()) {
                EnUzunSoz = soz;

            }
        }
        System.out.println("Sozlerin sayi: " + say);
        System.out.println("En uzun soz: " + EnUzunSoz);
    }
}
