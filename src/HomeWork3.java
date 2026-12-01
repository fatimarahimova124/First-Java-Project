import java.util.Arrays;

public class HomeWork3 {
    static void main(String[] args) {

        double[] numbers = {100, 90, 300, 20};
        Arrays.sort(numbers);
        System.out.println("En ucuz: " + numbers[0]);
        System.out.println("En bahali: " + numbers[numbers.length-1]);
        double average = (numbers[0] + numbers[1] + numbers[2] + numbers[3])/numbers.length;
        System.out.println("Orta qiymet: " + average);
    }
}
