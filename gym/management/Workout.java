package gym.management;


import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Workout implements Serializable {

    private String name;
    private int duration;
    private int caloriesBurned;
    private List<Exercise> exercises;
    private LocalDateTime timestamp;   // For progress reports

    // Used in GymManagementSystem
    public Workout(String name, int duration) {
        this.name = name;
        this.duration = duration;
        this.caloriesBurned = 0;
        this.exercises = new ArrayList<>();
        this.timestamp = LocalDateTime.now();
    }

    // Used by Member logging: new Workout(type, duration, calories)
    public Workout(String name, int duration, int caloriesBurned) {
        this.name = name;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.exercises = new ArrayList<>();
        this.timestamp = LocalDateTime.now();
    }

    // Add a single exercise
    public void addExercise(Exercise e) {
        exercises.add(e);
    }

    // Add two exercises (GymManagementSystem uses this)
    public void addExercises(Exercise e1, Exercise e2) {
        exercises.add(e1);
        exercises.add(e2);
    }

    // Overload to allow one exercise too
    public void addExercises(Exercise e) {
        exercises.add(e);
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    @Override
    public String toString() {
        return name + " (" + duration + " mins)";
    }

    // Inner Exercise class
    public class Exercise implements Serializable {
        private String exerciseName;
        private int sets;
        private int reps;

        public Exercise(String exerciseName, int sets, int reps) {
            this.exerciseName = exerciseName;
            this.sets = sets;
            this.reps = reps;
        }

        public String getExerciseName() {
            return exerciseName;
        }

        public int getSets() {
            return sets;
        }

        public int getReps() {
            return reps;
        }

        @Override
        public String toString() {
            return exerciseName + ": " + sets + " sets x " + reps;
        }
    }
}
