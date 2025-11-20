package bank_operations;

public class Withdraw extends Bank {

    public Withdraw(double accountBalance) {
        super(accountBalance);
    }

    public double withdraw(double amount) {
        if (amount > accountBalance) {
            System.out.println("Insufficient Balance!");
            return accountBalance;
        }

        accountBalance -= amount;
        return accountBalance;
    }
}
