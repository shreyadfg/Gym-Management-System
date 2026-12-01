package gym.management;

import java.io.Serializable;
import java.time.LocalDate;

// Abstract base class for all system users - Demonstrates: Abstract class, Hierarchical inheritance root

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String userId;
    protected String name;
    protected String password;
    protected String role;
    protected LocalDate registrationDate;
    
    // Overloaded constructors
    public User(String userId, String name, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.password = password;
        this.role = role;
        this.registrationDate = LocalDate.now();
    }
    
    public User(String userId, String name, String password) {
        this(userId, name, password, "USER");
    }
    
    // Abstract methods to be implemented by subclasses
    public abstract void displayDashboard();
    public abstract boolean hasPermission(String action);
    
    // Concrete methods
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
    
    // Getters and setters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getRole() { return role; }
    
    
    public String toString() {
        return String.format("User[ID=%s, Name=%s, Role=%s]", userId, name, role);
    }
    public String getPassword() {
    return password;
}

}