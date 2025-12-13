import java.io.Serializable;
import java.util.Scanner;

public class CheckingAccount implements HasMenu, Serializable {
    private double balance;

    public CheckingAccount() {
        this.balance = 0.0;
    }

    public CheckingAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getBalanceString() {
        return String.format("$%.2f", balance);
    }

    
    public String menu() {
        return "\nAccount menu\n0) quit\n1) check balance\n2) make a deposit\n3) make a withdrawal\n";
    }

    
    public void start() {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println(menu());
            System.out.print("Please enter 0-3: ");
            int choice = input.nextInt();
            switch (choice) {
                case 0 -> running = false;
                case 1 -> System.out.println("Your balance is: " + getBalanceString());
                case 2 -> makeDeposit();
                case 3 -> makeWithdrawal();
            }
        }
    }

    public void makeDeposit() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter deposit amount: ");
        double amount = input.nextDouble();
        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void makeWithdrawal() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter withdrawal amount: ");
        double amount = input.nextDouble();
        balance -= amount;
        System.out.println("Withdrawal successful.");
    }
}

