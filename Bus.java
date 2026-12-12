// MULTILEVEL INHERITANCE: Transport -> LandVehicle -> Bus
public class Bus extends LandVehicle {

    // ENCAPSULATION: private fields
    private int busNo;
    private String busName;

    // A method that belongs only to Bus (extra feature of the child class)
    public void drop() {
        try {
            System.out.println("Bus is dropping passengers");
        } catch (Exception e) {
            System.out.println("Bus Drop Error: " + e.getMessage());
        }
    }

    // METHOD OVERRIDING: overrides displayInfo() of Transport/LandVehicle.
    // Transport t = new Bus(); t.displayInfo(); -> this is RUNTIME POLYMORPHISM.
    @Override
    public void displayInfo() {
        try {
            System.out.println("Bus No: " + busNo);
            System.out.println("Bus Name: " + busName);
        } catch (Exception e) {
            System.out.println("Bus Display Error: " + e.getMessage());
        }
    }
}
