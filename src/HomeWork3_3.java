import java.util.Arrays;

public class HomeWork3_3 {
    static void main(String[] args) {

     int[] number1 = {2, 4, 7, 9};
     int[] number2 = {4, 2, 9, 7};
     System.out.println(Arrays.equals(number1, number2));
     Arrays.sort(number2);
     System.out.println(Arrays.equals(number1,number2));
//Sıralamadan sonra elementlərin mövqeyi/indeksi eyniləşdiyinə görə true qaytarır

    }
}
