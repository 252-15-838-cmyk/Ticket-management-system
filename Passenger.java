// Passenger implements PassengerInterface -> INTERFACE IMPLEMENTATION (Abstraction)
public class Passenger implements PassengerInterface {

    // ENCAPSULATION: all fields are private, so they cannot be accessed directly
    // from outside the class. They can only be read through public getter methods.
    private int passengerId;
    private String name;
    private String phoneNo;
    private String address;

    // CONSTRUCTOR (parameterized): initializes the object when it is created.
    // It also performs VALIDATION and throws exceptions for invalid input (EXCEPTION HANDLING).
    public Passenger(int passengerId, String name, String phoneNo, String address) {
        if (passengerId <= 0) {
            throw new IllegalArgumentException("Invalid Passenger ID!");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger name cannot be empty!");
        }
        if (phoneNo == null || phoneNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty!");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty!");
        }

        // 'this' keyword refers to the current object's field,
        // used here because the parameter name is the same as the field name.
        this.passengerId = passengerId;
        this.name = name;
        this.phoneNo = phoneNo;
        this.address = address;
    }

    // METHOD OVERLOADING (compile-time polymorphism): bookTicket() with no parameter.
    // @Override: this method implements the abstract method of PassengerInterface.
    @Override
    public Ticket bookTicket() {
        try { // try-catch handles exceptions
            // Creates a Ticket object (association: Passenger creates/uses Ticket)
            return new Ticket(passengerId, "Unknown", 0.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ticket Booking Error: " + e.getMessage());
            return null;
        }
    }

    // METHOD OVERLOADING: same method name bookTicket(), but with a different
    // parameter list (String destination). The compiler picks the right one.
    @Override
    public Ticket bookTicket(String destination) {
        try {
            if (destination == null || destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Destination cannot be empty!");
            }
            return new Ticket(passengerId, destination, 0.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ticket Booking Error: " + e.getMessage());
            return null;
        }
    }

    // GETTER methods -> ENCAPSULATION (safe read access to private data)
    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getPhoneNo() {
        return phoneNo;
    }

    @Override
    public String getAddress() {
        return address;
    }

    // METHOD OVERRIDING: implements the abstract method from the interface
    @Override
    public void displayInfo() {
        try {
            System.out.println("Passenger ID: " + passengerId);
            System.out.println("Name: " + name);
            System.out.println("Phone: " + phoneNo);
            System.out.println("Address: " + address);
        } catch (Exception e) {
            System.out.println("Passenger Display Error: " + e.getMessage());
        }
    }
}
