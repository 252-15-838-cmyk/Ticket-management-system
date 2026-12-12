// MULTILEVEL INHERITANCE: Transport -> WaterVehicle -> Ship
public class Ship extends WaterVehicle {

    // ENCAPSULATION: private fields
    private int shipNo;
    private String name;

    // A method that belongs only to Ship
    public void sail() {
        try {
            System.out.println("Ship is sailing");
        } catch (Exception e) {
            System.out.println("Ship Sailing Error: " + e.getMessage());
        }
    }

    // METHOD OVERRIDING (supports runtime polymorphism)
    @Override
    public void displayInfo() {
        try {
            System.out.println("Ship No: " + shipNo);
            System.out.println("Name: " + name);
        } catch (Exception e) {
            System.out.println("Ship Display Error: " + e.getMessage());
        }
    }
}
