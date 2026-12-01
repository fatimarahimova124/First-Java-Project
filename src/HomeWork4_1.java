public class HomeWork4_1 {
    static void main(String[] args) {


       String sentence = "Your code is: 839204. It expires in 5 min.";
       String code = sentence.substring(14,20);
       int num = Integer.parseInt(code);
       System.out.println("Kod: "+ num);

    }
}
