public class Admin extends User {
    
    public Admin() {
        super("admin", "0000"); 
    }

    
    public String menu() {
        return "Admin Menu\n0) Exit this menu\n1) Full customer report\n2) Add user\n3) Apply interest to savings accounts";
    }

   
    public void start() { }

   
    public String getReport() {
        return "Admin: " + getUsername();
    }
}

