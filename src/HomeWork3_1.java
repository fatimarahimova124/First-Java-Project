import java.util.Arrays;

public class HomeWork3_1 {
    static void main(String[] args) {

        int[] numbers = {10, 50, 30, 90};
        int newnum = numbers[0];
        numbers[0] = numbers[3];
        numbers [3] = newnum;
        System.out.println(Arrays.toString(numbers));


    }
}
