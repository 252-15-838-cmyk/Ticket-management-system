// INHERITANCE: WaterVehicle is a child class of Transport (uses 'extends').
public class WaterVehicle extends Transport {

    // ENCAPSULATION: private fields
    private int waterVehicleId;
    private String waterVehicleName;

    // METHOD OVERRIDING: redefines displayInfo() of the parent class
    @Override
    public void displayInfo() {
        try {
            System.out.println("Water Vehicle ID: " + waterVehicleId);
            System.out.println("Water Vehicle Name: " + waterVehicleName);
        } catch (Exception e) {
            System.out.println("Water Vehicle Display Error: " + e.getMessage());
        }
    }
}
