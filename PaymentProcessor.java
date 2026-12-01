package gym.management;

// Interface for payment processing
 
public interface PaymentProcessor {
    boolean processPayment(double amount);
    String getPaymentHistory();
}