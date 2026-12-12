// Payment implements PaymentInterface -> INTERFACE IMPLEMENTATION (Abstraction)
public class Payment implements PaymentInterface {

    // ENCAPSULATION: private fields
    private int paymentId;
    private double amount;
    private String paymentMethod;
    private String status;

    // CONSTRUCTOR (parameterized) with VALIDATION (throws IllegalArgumentException)
    public Payment(int paymentId, double amount, String paymentMethod, String status) {
        if (paymentId <= 0) {
            throw new IllegalArgumentException("Invalid Payment ID!");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero!");
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment method cannot be empty!");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment status cannot be empty!");
        }

        this.paymentId = paymentId;     // 'this' keyword
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    // METHOD OVERRIDING: implements the abstract method of PaymentInterface
    @Override
    public void makePayment() {
        try {
            System.out.println("Payment of " + amount + " made by " + paymentMethod);
        } catch (Exception e) {
            System.out.println("Payment Error: " + e.getMessage());
        }
    }

    // OVERRIDING. The private field 'status' is modified inside the class
    // itself, which is ENCAPSULATION (data changed only through methods).
    @Override
    public void confirmPayment() {
        try {
            status = "Confirmed";
            System.out.println("Payment confirmed");
        } catch (Exception e) {
            System.out.println("Confirmation Error: " + e.getMessage());
        }
    }

    // METHOD OVERRIDING
    @Override
    public void displayPayment() {
        try {
            System.out.println("Payment ID: " + paymentId);
            System.out.println("Amount: " + amount);
            System.out.println("Method: " + paymentMethod);
            System.out.println("Status: " + status);
        } catch (Exception e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }
}
