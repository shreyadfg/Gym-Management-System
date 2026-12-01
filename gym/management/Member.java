package gym.management;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Member class - Demonstrates: Hierarchical inheritance, Wrapper classes usage
public class Member extends User implements Trackable {
    private Membership membership;
    private String assignedTrainerId;
    private List<Workout> workoutHistory;
    private ProgressReport progressReport;

    // Wrapper class usage for nullable fields
    private Double currentWeight;
    private Double targetWeight;
    private Double bmi;
    private Integer age;

    // Overloaded constructors
    public Member(String userId, String name, String password, Membership membership,
                  Double weight, Integer age) {
        super(userId, name, password, "MEMBER");
        this.membership = membership;
        this.currentWeight = weight;
        this.age = age;
        this.workoutHistory = new ArrayList<>();
        this.progressReport = new ProgressReport(this);
    }

    public Member(String userId, String name, String password, Membership membership) {
        this(userId, name, password, membership, null, null);
    }


    public void displayDashboard() {
        System.out.println("\n=== MEMBER DASHBOARD ===");
        System.out.println("Member: " + name);
        System.out.println("Membership: " + membership.getPlanType());
        System.out.println("Valid Until: " + membership.getEndDate());
        if (currentWeight != null) {
            System.out.println("Current Weight: " + currentWeight + " kg");
        }
        System.out.println("\n1. Log Workout");
        System.out.println("2. View Progress Report");
        System.out.println("3. View Workout History");
        System.out.println("4. View Trainer Details");
    }


    public boolean hasPermission(String action) {
        return action.equals("LOG_WORKOUT") || action.equals("VIEW_PROGRESS") ||
               action.equals("VIEW_TRAINER");
    }

    // Trackable interface implementation
    public void trackProgress() {
        progressReport.generateReport();
    }


    public Map<String, Double> getMetrics() {
        Map<String, Double> metrics = new HashMap<>();
        if (currentWeight != null) metrics.put("weight", currentWeight);
        if (bmi != null) metrics.put("bmi", bmi);
        if (targetWeight != null) metrics.put("targetWeight", targetWeight);
        return metrics;
    }
public Integer getAge() {
    return age;
}

    // Overloaded methods for logging workouts
    public void logWorkout(String exerciseType, int duration) {
        Workout workout = new Workout(exerciseType, duration);
        workoutHistory.add(workout);
        System.out.println("Workout logged: " + exerciseType + " for " + duration + " minutes");
    }

    public void logWorkout(String exerciseType, int duration, int calories) {
        Workout workout = new Workout(exerciseType, duration, calories);
        workoutHistory.add(workout);
        System.out.println("Workout logged: " + exerciseType + " - " + calories + " calories burned");
    }

    public void logWorkout(Workout workout) {
        workoutHistory.add(workout);
        System.out.println("Custom workout logged successfully");
    }

    public void updateWeight(double newWeight) {
        this.currentWeight = newWeight;
        calculateBMI();
    }

    public void setTargetWeight(double target) {
        this.targetWeight = target;
    }

    private void calculateBMI() {
        // Simplified BMI calculation (placeholder)
        if (currentWeight != null) {
            this.bmi = currentWeight / 2.8;
        }
    }

    public void setTrainer(String trainerId) {
        this.assignedTrainerId = trainerId;
    }

    public Membership getMembership() { return membership; }
    public List<Workout> getWorkoutHistory() { return workoutHistory; }
    public ProgressReport getProgressReport() { return progressReport; }
}
