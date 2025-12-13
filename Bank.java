import java.io.*;
import java.util.Scanner;

public class Bank implements HasMenu {
    private Admin admin;
    private CustomerList customers;

    public Bank() {
        admin = new Admin();
        customers = new CustomerList();
        loadSampleCustomers();
    }

    private void loadSampleCustomers() {
        customers.add(new Customer("Alice", "1111", new CheckingAccount(1000), new SavingsAccount(1000)));
        customers.add(new Customer("Bob", "2222", new CheckingAccount(), new SavingsAccount()));
    }

    
    public String menu() {
        return "\nBank Menu\n0) Exit system\n1) Login as admin\n2) Login as customer\n";
    }

    
    public void start() {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println(menu());
            System.out.print("Action: ");
            int choice = input.nextInt();
            switch (choice) {
                case 0 -> running = false;
                case 1 -> adminStart();
                case 2 -> customerLogin();
            }
        }
    }

    private void adminStart() {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println(admin.menu());
            System.out.print("Action: ");
            int choice = input.nextInt();
            switch (choice) {
                case 0 -> running = false;
                case 1 -> fullCustomerReport();
                case 2 -> addUser();
                case 3 -> applyInterest();
            }
        }
    }

    private void fullCustomerReport() {
        for (Customer c : customers) {
            System.out.println(c.getReport());
        }
    }

    private void addUser() {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("PIN: ");
        String pin = input.nextLine();
        customers.add(new Customer(name, pin, new CheckingAccount(), new SavingsAccount()));
        System.out.println("User added.");
    }

    private void applyInterest() {
        for (Customer c : customers) {
            c.savings.calcInterest();
        }
        System.out.println("Interest applied.");
    }

    private void customerLogin() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter username: ");
        String uname = input.nextLine();
        System.out.print("Enter PIN: ");
        String pin = input.nextLine();
        for (Customer c : customers) {
            if (c.login(uname, pin)) {
                System.out.println("Login Successful");
                c.start();
                return;
            }
        }
        System.out.println("Login failed.");
    }
}

