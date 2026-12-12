// INTERFACE (Abstraction): defines the contract for the Passenger class.
// Both overloaded versions of bookTicket() are declared here.
public interface PassengerInterface {
    Ticket bookTicket();                    // abstract method (no parameter)
    Ticket bookTicket(String destination);  // abstract method (overloaded version)
    String getName();                       // abstract method
    String getPhoneNo();                    // abstract method
    String getAddress();                    // abstract method
    void displayInfo();                     // abstract method
}
