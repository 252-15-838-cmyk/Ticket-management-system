// INTERFACE (Abstraction): defines the contract for the Ticket class.
// The Ticket class implements this interface and provides the method bodies.
public interface TicketInterface {
    int getTicketId();       // abstract method
    String getDestination(); // abstract method
    double getFare();        // abstract method
    void displayTicket();    // abstract method
}
