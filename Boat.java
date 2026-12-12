// MULTILEVEL INHERITANCE: Transport -> WaterVehicle -> Boat
public class Boat extends WaterVehicle {

    // ENCAPSULATION: private fields
    private int boatNo;
    private String name;

    // METHOD OVERRIDING (supports runtime polymorphism)
    @Override
    public void displayInfo() {
        try {
            System.out.println("Boat No: " + boatNo);
            System.out.println("Name: " + name);
        } catch (Exception e) {
            System.out.println("Boat Display Error: " + e.getMessage());
        }
    }
}
