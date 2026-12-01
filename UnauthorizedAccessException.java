package gym.management;

// Exception for unauthorized access attempts

public class UnauthorizedAccessException extends Exception {
    public UnauthorizedAccessException(String message) {
        super(message);
    }
}