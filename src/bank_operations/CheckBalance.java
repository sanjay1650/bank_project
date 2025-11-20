package bank_operations;

public class CheckBalance extends Bank {

    public CheckBalance(double accountBalance) {
        super(accountBalance);
    }

    public void showBalance() {
        System.out.println("Current Balance: " + accountBalance);
    }
}
