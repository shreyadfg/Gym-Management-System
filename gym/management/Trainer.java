package gym.management;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Trainer class - Demonstrates: Multiple inheritance (implements 2 interfaces)

public class Trainer extends User implements Trackable, Schedulable {
    private List<String> certifications;
    private Map<String, String> memberSchedules;
    private String schedule;
    private Double rating;
    private Integer membersHandled;
    
    // Overloaded constructors
    public Trainer(String userId, String name, String password, List<String> certifications) {
        super(userId, name, password, "TRAINER");
        this.certifications = certifications;
        this.memberSchedules = new HashMap<>();
        this.rating = 0.0;
        this.membersHandled = 0;
    }
    
    public Trainer(String userId, String name, String password) {
        this(userId, name, password, new ArrayList<>());
    }
    
    
    public void displayDashboard() {
        System.out.println("\n=== TRAINER DASHBOARD ===");
        System.out.println("Trainer: " + name);
        System.out.println("Rating: " + rating);
        System.out.println("Members Handled: " + membersHandled);
        System.out.println("\n1. View Assigned Members");
        System.out.println("2. Create Workout Plan");
        System.out.println("3. Track Member Progress");
        System.out.println("4. View Schedule");
    }
    
    
    public boolean hasPermission(String action) {
        return action.equals("CREATE_WORKOUT") || action.equals("VIEW_MEMBERS") || 
               action.equals("TRACK_PROGRESS");
    }
    
    // Trackable interface implementation
    
    public void trackProgress() {
        System.out.println("Tracking progress for " + membersHandled + " members");
    }
    
    
    public Map<String, Double> getMetrics() {
        Map<String, Double> metrics = new HashMap<>();
        metrics.put("rating", rating);
        metrics.put("membersHandled", membersHandled.doubleValue());
        return metrics;
    }
    
    // Schedulable interface implementation
    
    public void createSchedule(String schedule) {
        this.schedule = schedule;
        System.out.println("Schedule created for trainer: " + name);
    }
    
    
    public String viewSchedule() {
        return schedule != null ? schedule : "No schedule set";
    }
    
    // Vararg method for assigning multiple members
    public void assignMembers(Member... members) {
        for (Member member : members) {
            memberSchedules.put(member.getUserId(), "Standard Schedule");
            membersHandled++;
        }
        System.out.println("Assigned " + members.length + " members to trainer " + name);
    }
    
    public void updateRating(double newRating) {
        this.rating = newRating;
    }
    
    public List<String> getCertifications() {
        return certifications;
    }
}