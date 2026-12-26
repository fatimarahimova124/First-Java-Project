package Class;

public class BankAccount {
    String accountNumber;
    double balance;

    static int counter = 1;

    BankAccount(double balance) {
        this.accountNumber = String.format("AZ%04d", counter);
        counter++;
        this.balance = balance;
    }

    void transfer (BankAccount to, double amount) {
        if(amount > 0 && balance >= amount) {
            this.balance -= balance;
            to.balance += amount;

            System.out.println(amount + "AZN kocuruldu");
        } else {
            System.out.println("Balans kifayet etmir!");
        }
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(1000);
        BankAccount b2 = new BankAccount(300);
        BankAccount b3 = new BankAccount(700);

        System.out.println("Hesab 1: " + b1.accountNumber);
        System.out.println("Hesab 2: " + b2.accountNumber);
        System.out.println("Hesab 3: " + b3.accountNumber);


        b1.transfer(b2, 200);
        System.out.println("Hesab 1 balansi: " + b1.balance);
        System.out.println("Hesab 2 balansi: " + b2.balance);
    }
}
