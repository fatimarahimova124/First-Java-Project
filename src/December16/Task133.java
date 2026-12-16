package December16;

import java.util.Arrays;

public class Task133 {
    public static void main(String[] args) {

        int [] array = {5, 8, 12, 9, 10};

        for (int i = 0; i < array.length/2; i++) {
            int temp = array [i];
            array [i] = array[array.length - 1 - i];
            array [array.length - 1 - i] = temp;

        }
        System.out.println("Tersine cevrilmis massiv: " + Arrays.toString(array));

        }

    }

