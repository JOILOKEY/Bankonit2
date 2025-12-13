import java.io.Serializable;

public class Customer extends User implements Serializable {
    public CheckingAccount checking;
    public SavingsAccount savings;

   
    public Customer(String username, String pin, CheckingAccount checking, SavingsAccount savings) {
        super(username, pin);   
        this.checking = checking;
        this.savings = savings;
    }

   
    public void start() {
        System.out.println("Starting customer menu...");
        
    }

    
    public String menu() {
        return "Customer Menu\n1) Checking Account\n2) Savings Account\n3) Quit";
    }

    
  
    public String getReport() {
        return "User: " + getUsername() + ", Checking: $" + checking.getBalance() + ", Savings: $" + savings.getBalance();
    }

    
    public boolean login(String uname, String pin) {
        return getUsername().equals(uname) && getPin().equals(pin);
    }
}

