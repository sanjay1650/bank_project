package bank_operations;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Bank bank = new Bank(balance);
        Deposit deposit = new Deposit(balance);
        Withdraw withdraw = new Withdraw(balance);
        CheckBalance check = new CheckBalance(balance);

        while (true) {
            System.out.println("\n------- BANK MENU --------");
            System.out.println("1. Account Details");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.println("--------------------------");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bank.displayDetails();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double dAmount = sc.nextDouble();
                    balance = deposit.deposit(dAmount); // update
                    bank.accountBalance = balance;
                    withdraw.accountBalance = balance;
                    check.accountBalance = balance;
                    System.out.println("Amount Deposited Successfully!");
                    break;

                case 3:
                    System.out.print("Enter withdraw amount: ");
                    double wAmount = sc.nextDouble();
                    balance = withdraw.withdraw(wAmount); // update
                    bank.accountBalance = balance;
                    deposit.accountBalance = balance;
                    check.accountBalance = balance;
                    System.out.println("Transaction Completed!");
                    break;

                case 4:
                    check.accountBalance = balance;
                    check.showBalance();
                    break;

                case 5:
                    System.out.println("Thank you for using SBI Bank!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
    }
}
