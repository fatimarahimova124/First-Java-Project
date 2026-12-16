package December16;

public class Task137 {
    public static void main(String[] args) {
            String metn = "Java 14 proqramlasdirma dilidir";

            int boyuk = 0;
            int kicik = 0;
            int reqem = 0;
            int bosluq = 0;

            for (int i = 0; i < metn.length(); i++) {

                char ch = metn.charAt(i);

                if (Character.isUpperCase(ch)) {
                    boyuk++;
                }
                if (Character.isLowerCase(ch)) {
                    kicik++;
                }
                if (Character.isDigit(ch)) {
                    reqem++;
                }
                if (ch == ' ') {
                    bosluq++;
                }


            }
        System.out.println("Boyuk herflerin sayi: " + boyuk);
        System.out.println("Kicik herflerin sayi: " + kicik);
        System.out.println("Reqemlerin sayi: " + reqem);
        System.out.println("Bosluqlarin sayi: " + bosluq);

    }
}
