public class HomeWork4 {
    static void main(String[] args) {

        String number1 = "€2.450,75";
        String number2 = number1.replace("€","").replace(".", "").replace(",",".");
        double newnum = Double.parseDouble(number2);
        System.out.println(newnum);
    }
}
