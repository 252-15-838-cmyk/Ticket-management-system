// MULTILEVEL INHERITANCE: Transport -> AirVehicle -> Airplane
public class Airplane extends AirVehicle {

    // ENCAPSULATION: private fields
    private String wingType;
    private String airplaneName;

    // A method that belongs only to Airplane
    public void takeOFF() {
        try {
            System.out.println("Airplane is taking off");
        } catch (Exception e) {
            System.out.println("Airplane Takeoff Error: " + e.getMessage());
        }
    }

    // METHOD OVERRIDING (supports runtime polymorphism)
    @Override
    public void displayInfo() {
        try {
            System.out.println("Wing Type: " + wingType);
            System.out.println("Airplane Name: " + airplaneName);
        } catch (Exception e) {
            System.out.println("Airplane Display Error: " + e.getMessage());
        }
    }
}
