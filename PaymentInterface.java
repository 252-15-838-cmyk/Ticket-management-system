// INTERFACE (Abstraction): it only declares method signatures, without bodies.
// Any class that implements this interface must provide the body of every method.
public interface PaymentInterface {
    void makePayment();     // abstract method (implicitly public abstract)
    void confirmPayment();  // abstract method
    void displayPayment();  // abstract method
}
