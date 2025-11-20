# Bank Operations – Java OOP Project

This project demonstrates Object-Oriented Programming (OOP) concepts in Java using simple bank operations such as displaying account details, depositing money, and withdrawing money.

## Project Structure

```
bank_operations/
│── Bank.java
│── Deposit.java
│── Withdraw.java
│── Main.java
```

## OOP Concepts Used

- **Inheritance:** `Deposit` and `Withdraw` extend the `Bank` class.
- **Encapsulation:** Account balance is stored and updated through class methods.
- **Abstraction:** The `Bank` class provides the base structure for all operations.
- **Polymorphism:** Subclasses override behavior for deposit and withdraw actions.

## How to Run in VS Code

1. Install **JDK** and **Java Extension Pack**.
2. Open VS Code → **File → Open Folder** → select the project.
3. Open `Main.java`.
4. Click **Run** or press `Ctrl + F5`.

## Expected Output

```
---- Bank Details ----
UserName      : Sanjay
AccountNumber : 12345679
Address       : siddipet
Bank Name     : SBI
Account Balance : 10000.0

--- Deposit Successful ---
Deposited Amount : 5000.0
New Balance      : 15000.0

--- Withdrawal Successful ---
Withdrawn Amount : 300.0
New Balance      : 14700.0
```

## Purpose

A beginner-friendly Java project to understand how multiple classes work together using OOP concepts in real-time banking operations.
