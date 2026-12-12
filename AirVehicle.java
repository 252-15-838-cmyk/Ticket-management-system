// INHERITANCE: AirVehicle is a child class of Transport (uses 'extends').
public class AirVehicle extends Transport {

    // ENCAPSULATION: private fields
    private String airVehicleName;
    private int airVehicleId;

    // METHOD OVERRIDING: redefines displayInfo() of the parent class
    @Override
    public void displayInfo() {
        try {
            System.out.println("Air Vehicle Name: " + airVehicleName);
            System.out.println("Air Vehicle ID: " + airVehicleId);
        } catch (Exception e) {
            System.out.println("Air Vehicle Display Error: " + e.getMessage());
        }
    }
}
