package bank_operations;

public class Deposit extends Bank {

    public Deposit(double accountBalance) {
        super(accountBalance);
    }

    public double deposit(double amount) {
        accountBalance += amount;
        return accountBalance;
    }
}
