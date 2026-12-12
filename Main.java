// Main class: the program starts here (main method is the entry point).
public class Main {
    public static void main(String[] args) {
        try { // EXCEPTION HANDLING: all code runs inside try

            // ----- Passenger objects (CONSTRUCTOR call) -----
            // INTERFACE REFERENCE: PassengerInterface variable holds a Passenger object (polymorphism)
            PassengerInterface p1 = new Passenger(1, "Rahim", "01700000000", "Dhaka");
            PassengerInterface p2 = new Passenger(2, "Karim", "01800000000", "Savar");

            // ----- Ticket objects -----
            // METHOD OVERLOADING: bookTicket(String) and bookTicket() are different versions
            TicketInterface t1 = p1.bookTicket("Chittagong"); // version with parameter
            TicketInterface t2 = p2.bookTicket();             // version without parameter

            // ----- Payment objects -----
            PaymentInterface pay1 = new Payment(1, 500.0, "Cash", "Pending");
            PaymentInterface pay2 = new Payment(2, 1200.0, "bKash", "Pending");

            // ----- Transport objects (all 6 vehicles) -----
            // RUNTIME POLYMORPHISM + UPCASTING: parent reference (Transport) holds child objects.
            // Land vehicles (Transport -> LandVehicle -> Bus / Train)
            Transport bus = new Bus();
            Transport train = new Train();
            // Water vehicles (Transport -> WaterVehicle -> Ship / Boat)
            Transport ship = new Ship();
            Transport boat = new Boat();
            // Air vehicles (Transport -> AirVehicle -> Airplane / Helicopter)
            Transport airplane = new Airplane();
            Transport helicopter = new Helicopter();

            // ----- Output for Passenger 1 and Ticket 1 -----
            System.out.println("===== Passenger 1 =====");
            p1.displayInfo();
            t1.displayTicket();

            // ----- Output for Passenger 2 and Ticket 2 -----
            System.out.println("\n===== Passenger 2 =====");
            p2.displayInfo();
            t2.displayTicket();

            // ----- Output for Payment 1 -----
            System.out.println("\n===== Payment 1 =====");
            pay1.makePayment();
            pay1.confirmPayment();
            pay1.displayPayment();

            // ----- Output for Payment 2 -----
            System.out.println("\n===== Payment 2 =====");
            pay2.makePayment();
            pay2.confirmPayment();
            pay2.displayPayment();

            // ----- Output for Transport (same method call displayInfo(), different output) -----
            // Each call runs the OVERRIDDEN displayInfo() of the actual object (RUNTIME POLYMORPHISM).
            System.out.println("\n===== Land Vehicle 1: Bus =====");
            bus.displayInfo();
            ((Bus) bus).drop();               // DOWNCASTING: needed to call a method that belongs only to Bus

            System.out.println("\n===== Land Vehicle 2: Train =====");
            train.displayInfo();
            ((Train) train).start();          // DOWNCASTING to call Train's own method

            System.out.println("\n===== Water Vehicle 1: Ship =====");
            ship.displayInfo();
            ((Ship) ship).sail();             // DOWNCASTING to call Ship's own method

            System.out.println("\n===== Water Vehicle 2: Boat =====");
            boat.displayInfo();               // Boat has no extra method, only the overridden displayInfo()

            System.out.println("\n===== Air Vehicle 1: Airplane =====");
            airplane.displayInfo();
            ((Airplane) airplane).takeOFF();  // DOWNCASTING to call Airplane's own method

            System.out.println("\n===== Air Vehicle 2: Helicopter =====");
            helicopter.displayInfo();
            ((Helicopter) helicopter).takeOFF(); // DOWNCASTING to call Helicopter's own method

        } catch (IllegalArgumentException e) { // specific exception is caught first
            System.out.println("Input Error: " + e.getMessage());
        } catch (Exception e) {                // general exception is caught last
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
}
