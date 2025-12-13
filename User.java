import java.io.Serializable;

public abstract class User implements HasMenu, Serializable {
    private String username;
    private String pin;

    public User() {
        
    }

    public User(String username, String pin) {
        this.username = username;
        this.pin = pin;
    }

    public String getUsername() {
        return username;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public abstract String getReport();
}

