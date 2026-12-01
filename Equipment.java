package gym.management;
 
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Equipment {
    private String equipmentId;
    private String name;
    private String status; // "Available", "In Use", "Maintenance"
    private LocalDateTime lastUsed;
    private int usageCount;
    
    public Equipment(String equipmentId, String name) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.status = "Available";
        this.usageCount = 0;
    }
    
    public void logUsage(String memberId) {
        this.status = "In Use";
        this.lastUsed = LocalDateTime.now();
        this.usageCount++;
    }
    
    public void releaseEquipment() {
        this.status = "Available";
    }
    
    public String getStatus() { return status; }
    public String getName() { return name; }
}