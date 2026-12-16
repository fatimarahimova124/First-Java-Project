package December16;

public class Task141 {
    public static void main(String[] args) {
        String[] prices = {"$19.99", "$5.50", "$1,024.00"};
        double sum = 0;

        for (String price: prices) {

            price = price.replace("$","").replace(",", "");
            double value = Double.parseDouble(price);
            sum+= value;
        }
        String total = "$1,049.49";
        total = total.replace("$", "").replace(",", "");
        double newtotal = Double.parseDouble(total);

        if (sum == newtotal) {
            System.out.println("Total price duzgundur");
        } else {
            System.out.println("Total price yanlisdir");
        }



    }
}
