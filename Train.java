// MULTILEVEL INHERITANCE: Transport -> LandVehicle -> Train
public class Train extends LandVehicle {

    // ENCAPSULATION: private fields
    private int trainNo;
    private double speed;

    // A method that belongs only to Train
    public void start() {
        try {
            System.out.println("Train has started");
        } catch (Exception e) {
            System.out.println("Train Start Error: " + e.getMessage());
        }
    }

    // METHOD OVERRIDING (supports runtime polymorphism)
    @Override
    public void displayInfo() {
        try {
            System.out.println("Train No: " + trainNo);
            System.out.println("Speed: " + speed);
        } catch (Exception e) {
            System.out.println("Train Display Error: " + e.getMessage());
        }
    }
}
