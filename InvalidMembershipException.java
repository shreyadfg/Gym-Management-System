package gym.management;

// Exception for invalid membership operations

public class InvalidMembershipException extends Exception {
    public InvalidMembershipException(String message) {
        super(message);
    }
}