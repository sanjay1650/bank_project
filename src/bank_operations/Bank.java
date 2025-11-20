package bank_operations;

public class Bank {

    public static String userName = "Sanjay";
    public static int accountNumber = 12345679;
    public static String address = "siddipet";
    public static String bankName = "SBI";

    public double accountBalance;

    public Bank(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void displayDetails() {
        System.out.println("User Name      : " + userName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Address        : " + address);
        System.out.println("Bank Name      : " + bankName);
    }
}
