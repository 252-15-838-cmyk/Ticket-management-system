// Ticket implements TicketInterface -> INTERFACE IMPLEMENTATION (Abstraction)
public class Ticket implements TicketInterface {

    // ENCAPSULATION: private fields
    private int ticketId;
    private String destination;
    private double fare;

    // CONSTRUCTOR (parameterized) with VALIDATION and exception throwing
    public Ticket(int ticketId, String destination, double fare) {
        if (ticketId <= 0) {
            throw new IllegalArgumentException("Invalid Ticket ID!");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty!");
        }
        if (fare < 0) {
            throw new IllegalArgumentException("Fare cannot be negative!");
        }

        this.ticketId = ticketId;       // 'this' keyword: refers to the current object
        this.destination = destination;
        this.fare = fare;
    }

    // GETTERS -> ENCAPSULATION. @Override -> implementing interface methods (overriding).
    @Override
    public int getTicketId() {
        return ticketId;
    }

    @Override
    public String getDestination() {
        return destination;
    }

    @Override
    public double getFare() {
        return fare;
    }

    @Override
    public void displayTicket() {
        try {
            System.out.println("Ticket ID: " + ticketId);
            System.out.println("Destination: " + destination);
            System.out.println("Fare: " + fare);
        } catch (Exception e) {
            System.out.println("Ticket Display Error: " + e.getMessage());
        }
    }
}
