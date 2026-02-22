package org.example.Java_Self_Learning.Phase2.oops_concepts;

// Definition: Encapsulation is the bundling of data (variables) and methods (functions) that operate on the data into a single unit (class). It also restricts direct access to some of an object's components.
// In simple words: Encapsulation is like a capsule that protects the medicine inside. It keeps the data safe from outside interference and misuse.

// Example:
class BankAccount {
    // Private variables (data hiding)
    private String accountNumber;
    private double balance;

    // Constructor to initialize the account
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Initial balance cannot be negative.");
        }
    }

    // Public getter method to access the account number (read-only)
    public String getAccountNumber() {
        return accountNumber;
    }

    // Public getter method to access the balance (read-only)
    public double getBalance() {
        return balance;
    }

    // Public method to deposit money (controlled access)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Public method to withdraw money (controlled access)
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }
}

public class EncapsulationConcept {
    public static void main(String[] args) {
        // Create a BankAccount object
        BankAccount myAccount = new BankAccount("123456789", 1000.0);

        // Accessing data through public methods
        System.out.println("Account Number: " + myAccount.getAccountNumber());
        System.out.println("Current Balance: $" + myAccount.getBalance());

        // Trying to access private variables directly would cause an error
        // myAccount.balance = 5000; // Error: balance has private access in BankAccount

        // Modifying data through controlled methods
        myAccount.deposit(500.0);
        myAccount.withdraw(200.0);
        myAccount.withdraw(2000.0); // Should fail due to insufficient funds

        System.out.println("Final Balance: $" + myAccount.getBalance());
    }
}
