package gym.management;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//Admin class - Demonstrates: Hierarchical inheritance

public class Admin extends User {
    private List<String> adminLogs;
    
    public Admin(String userId, String name, String password) {
        super(userId, name, password, "ADMIN");
        this.adminLogs = new ArrayList<>();
    }
    
    @Override
    public void displayDashboard() {
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("1. Manage Memberships");
        System.out.println("2. Manage Trainers");
        System.out.println("3. View All Members");
        System.out.println("4. Generate Reports");
        System.out.println("5. System Settings");
    }
    
    @Override
    public boolean hasPermission(String action) {
        return true;  // Admin has all permissions
    }
    
    public void logAction(String action) {
        adminLogs.add(LocalDateTime.now() + ": " + action);
    }
}