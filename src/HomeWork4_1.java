public class HomeWork4_1 {
    static void main(String[] args) {


       String message = "Your code is: 839204. It expires in 5 min.";
       int start = message.indexOf(":") + 2;
       int end = message.indexOf(".", start);

       String code = message.substring(start,end);
       int Code = Integer.parseInt(code);
        System.out.println("Kod: " + Code);

    }
}
