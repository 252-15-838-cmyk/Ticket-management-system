// MULTILEVEL INHERITANCE: Transport -> AirVehicle -> Helicopter
public class Helicopter extends AirVehicle {

    // ENCAPSULATION: private fields
    private String helicopterName;
    private String colour;

    // A method that belongs only to Helicopter
    // (same name as Airplane's takeOFF, but a different class with different behavior)
    public void takeOFF() {
        try {
            System.out.println("Helicopter is taking off");
        } catch (Exception e) {
            System.out.println("Helicopter Takeoff Error: " + e.getMessage());
        }
    }

    // METHOD OVERRIDING (supports runtime polymorphism)
    @Override
    public void displayInfo() {
        try {
            System.out.println("Helicopter Name: " + helicopterName);
            System.out.println("Colour: " + colour);
        } catch (Exception e) {
            System.out.println("Helicopter Display Error: " + e.getMessage());
        }
    }
}
