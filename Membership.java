package gym.management;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Membership class – implements PaymentProcessor and uses a static nested class.
public class Membership implements Serializable, PaymentProcessor {

    private String membershipId;
    private PlanDetails planDetails;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isActive;
    private List<String> paymentHistory;

    /*
       Simple constructor used while loading members from file.
       Creates a basic 1-month plan with a default price.
      */
    public Membership(String planType) {
        this.membershipId = "MID-" + System.currentTimeMillis();   // auto generate simple id
        this.planDetails = new PlanDetails(planType, 1, 1000);
        this.startDate = LocalDate.now();
        this.endDate = startDate.plusMonths(1);
        this.isActive = true;
        this.paymentHistory = new ArrayList<>();
    }

    /*
       Overloaded constructor – used when creating a custom plan
       from inside the system.
       */
    public Membership(String membershipId, PlanDetails details, LocalDate start) {
        this.membershipId = membershipId;
        this.planDetails = details;
        this.startDate = start;
        this.endDate = start.plusMonths(details.getDurationMonths());
        this.isActive = true;
        this.paymentHistory = new ArrayList<>();
    }

    // Another overloaded constructor with plan details given directly
    public Membership(String membershipId, String planType, int months, double price) {
        this(membershipId, new PlanDetails(planType, months, price), LocalDate.now());
    }

    
     //  Static Nested Class – Holds basic plan information.
    
    public static class PlanDetails {
        private String planType;
        private int durationMonths;
        private double price;
        private List<String> benefits;

        public PlanDetails(String planType, int durationMonths, double price) {
            this.planType = planType;
            this.durationMonths = durationMonths;
            this.price = price;
            this.benefits = new ArrayList<>();
        }

        public void addBenefit(String benefit) {
            benefits.add(benefit);
        }

        public String getPlanType() { return planType; }
        public int getDurationMonths() { return durationMonths; }
        public double getPrice() { return price; }
        public List<String> getBenefits() { return benefits; }

        @Override
        public String toString() {
            return planType + " – " + durationMonths + " months – Rs. " + price;
        }
    }

    
     //  Payment Handling Section
    
    @Override
    public boolean processPayment(double amount) {
        String log = "Payment of Rs. " + amount + " on " + LocalDateTime.now();
        paymentHistory.add(log);
        System.out.println("Payment processed successfully.");
        return true;
    }

    public String getPaymentHistory() {
        StringBuilder sb = new StringBuilder("=== Payment History ===\n");
        for (String entry : paymentHistory) {
            sb.append(entry).append("\n");
        }
        return sb.toString();
    }

      // Utility Methods
    public boolean isValid() {
        return isActive && LocalDate.now().isBefore(endDate);
    }

    public void renewMembership(int months) throws InvalidMembershipException {
        if (!isActive) {
            throw new InvalidMembershipException("Cannot renew an inactive membership.");
        }
        endDate = endDate.plusMonths(months);
        System.out.println("Membership renewed till: " + endDate);
    }

    public String getPlanType() {
        return planDetails.getPlanType();
    }

    public String getMembershipId() {
        return membershipId;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public PlanDetails getPlanDetails() {
        return planDetails;
    }
}
