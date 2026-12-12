// INHERITANCE: LandVehicle is a child class of Transport (uses 'extends').
public class LandVehicle extends Transport {

    // ENCAPSULATION: private fields
    private int landTransportId;
    private String landTransportName;

    // METHOD OVERRIDING: redefines displayInfo() of the parent class (Transport)
    @Override
    public void displayInfo() {
        try {
            System.out.println("Land Transport ID: " + landTransportId);
            System.out.println("Land Transport Name: " + landTransportName);
        } catch (Exception e) {
            System.out.println("Land Vehicle Display Error: " + e.getMessage());
        }
    }
}
