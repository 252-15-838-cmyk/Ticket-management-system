// Transport is the PARENT (SUPER / BASE) class. It holds the common features
// of all vehicles. It is the root of the INHERITANCE hierarchy.
public class Transport {

    // ENCAPSULATION: private fields
    private int transportId;
    private String route;

    // No constructor is written, so Java provides a DEFAULT CONSTRUCTOR automatically.
    // That is why 'new Transport()' or 'new Bus()' works
    // (int fields default to 0, String fields default to null).

    // Child classes OVERRIDE this method (needed for runtime polymorphism).
    public void displayInfo() {
        try {
            System.out.println("Transport ID: " + transportId);
            System.out.println("Route: " + route);
        } catch (Exception e) {
            System.out.println("Transport Display Error: " + e.getMessage());
        }
    }
}
