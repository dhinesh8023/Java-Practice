
import java.util.Scanner;

abstract class BankAccount {

    final long accountNumber;
    double balance;

    static final double MIN_BALANCE = 1000;

    BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
            System.out.println("Minimum Balance: " + MIN_BALANCE);
        }
    }
}

class CurrentAccount extends BankAccount {

    final double overdraftLimit = 5000;

    CurrentAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (amount > 0 && balance - amount >= -overdraftLimit) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Overdraft Limit Exceeded!");
        }
    }
}

public class SecureBankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        System.out.print("Enter Account Type: ");
        String choice = sc.nextLine().trim();

        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account;

        if (choice.equals("1") || choice.equalsIgnoreCase("Savings Account")) {

            account = new SavingsAccount(accNo, balance);

        } else if (choice.equals("2") || choice.equalsIgnoreCase("Current Account")) {

            account = new CurrentAccount(accNo, balance);

        } else {

            System.out.println("Invalid Account Type!");
            sc.close();
            return;
        }

        System.out.print("Enter Deposit Amount: ");
        double deposit = sc.nextDouble();

        account.deposit(deposit);

        System.out.print("Enter Withdrawal Amount: ");
        double withdraw = sc.nextDouble();

        account.withdraw(withdraw);

        System.out.println("\n--- Account Details ---");
        account.displayBalance();

        sc.close();
    }
}
