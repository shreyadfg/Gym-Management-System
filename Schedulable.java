package gym.management;

// Interface for schedulable entities - supports scheduling functionality

public interface Schedulable {
    void createSchedule(String schedule);
    String viewSchedule();
}
