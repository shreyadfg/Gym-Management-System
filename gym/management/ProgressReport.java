package gym.management;
 
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class ProgressReport {
    private Member member;
    private Map<LocalDate, Double> weightHistory;
    private Map<LocalDate, Integer> workoutCount;
    
    public ProgressReport(Member member) {
        this.member = member;
        this.weightHistory = new HashMap<>();
        this.workoutCount = new HashMap<>();
    }
    
    // Overloaded report generation methods
    public void generateReport() {
        generateReport(7); // Default: weekly report
    }
    
    public void generateReport(int days) {
        System.out.println("\n=== PROGRESS REPORT (Last " + days + " days) ===");
        System.out.println("Member: " + member.getName());
        
        LocalDate startDate = LocalDate.now().minusDays(days);
        int totalWorkouts = 0;
        int totalCalories = 0;
        
        for (Workout workout : member.getWorkoutHistory()) {
            if (workout.getTimestamp().toLocalDate().isAfter(startDate)) {
                totalWorkouts++;
                totalCalories += workout.getCaloriesBurned();
            }
        }
        
        System.out.println("Total Workouts: " + totalWorkouts);
        System.out.println("Total Calories Burned: " + totalCalories);
        System.out.println("Average Calories/Workout: " + 
                          (totalWorkouts > 0 ? totalCalories / totalWorkouts : 0));
        
        Map<String, Double> metrics = member.getMetrics();
        if (metrics.containsKey("weight")) {
            System.out.println("Current Weight: " + metrics.get("weight") + " kg");
        }
        if (metrics.containsKey("bmi")) {
            System.out.println("BMI: " + metrics.get("bmi"));
        }
    }
    
    public void generateReport(String reportType, int days) {
        System.out.println("\n=== " + reportType.toUpperCase() + " REPORT ===");
        generateReport(days);
    }
}