# Transport and Ticket Booking System

*OOP Project (Java) - README*

## 1. About the Project

This is a simple console based Java project made to practice Object Oriented Programming. A passenger can book a ticket and make a payment, and the program also shows information of different types of vehicles (bus, train, ship, boat, airplane and helicopter).

The main aim of the project is to use the basic OOP concepts (encapsulation, inheritance, polymorphism and abstraction) in a small real life example.

## 2. Team Members

| Full Name | Student ID | Contact Details (Phone) |
|---|---|---|
| Sreedam Ghosh Sohag | 252-15-838 | 01740812840 |
| Mahatab Hasan | 252-15-860 | 01736520402 |
| Abdulla Bin Al Hasan | 252-15-883 | 01321083250 |
| Ananta Saha | 252-15-648 | 01825916071 |
| Rashed | 252-15-545 | 01770419411 |

### Task Allocation

| Name | ID | Task |
|---|---|---|
| Mahatab Hasan | 252-15-860 | Develop the Passenger class: fields, constructor, getters, `displayInfo()` and the overloaded `bookTicket()` methods. Connect passenger booking with Ticket. |
| Ananta Saha | 252-15-648 | Develop the Ticket, Helicopter and Airplane classes: ticket details, fare/destination methods, class-specific attributes/methods, and override `displayInfo()` where required. |
| Abdulla Bin Al Hasan | 252-15-883 | Develop the Transport base class and the AirVehicle, LandVehicle and WaterVehicle subclasses. Add constructors and `displayInfo()` overriding; maintain the inheritance structure. |
| Rashed | 252-15-545 | Develop the Payment class: payment creation, confirmation and display methods. Test the Ticket-Payment association. |
| Sreedam Ghosh Sohag | 252-15-838 | Develop the Ship, Boat, Bus and Train classes; integrate all classes, prepare/run Main, test runtime polymorphism and overall output, and help compile the project documentation. |

## 3. Work Distribution

| Class / File | Type | Purpose | Implemented by |
|---|---|---|---|
| Passenger | Class | Stores passenger details and books tickets | Mahatab Hasan |
| Ticket | Class | Stores ticket details (ID, destination, fare) | Ananta Saha |
| Payment | Class | Makes, confirms and displays a payment | Rashed |
| PassengerInterface | Interface | Contract for the Passenger class | Mahatab Hasan |
| TicketInterface | Interface | Contract for the Ticket class | Ananta Saha |
| PaymentInterface | Interface | Contract for the Payment class | Rashed |
| Transport | Parent class | Base class of all vehicles | Abdulla Bin Al Hasan |
| LandVehicle | Child class | Parent of Bus and Train | Abdulla Bin Al Hasan |
| WaterVehicle | Child class | Parent of Ship and Boat | Abdulla Bin Al Hasan |
| AirVehicle | Child class | Parent of Airplane and Helicopter | Abdulla Bin Al Hasan |
| Bus | Child class | Land vehicle with its own `drop()` method | Sreedam Ghosh Sohag |
| Train | Child class | Land vehicle with its own `start()` method | Sreedam Ghosh Sohag |
| Ship | Child class | Water vehicle with its own `sail()` method | Sreedam Ghosh Sohag |
| Boat | Child class | Water vehicle (only overrides `displayInfo`) | Sreedam Ghosh Sohag |
| Airplane | Child class | Air vehicle with its own `takeOFF()` method | Ananta Saha |
| Helicopter | Child class | Air vehicle with its own `takeOFF()` method | Ananta Saha |
| Main | Main class | Creates the objects and runs the program | Sreedam Ghosh Sohag |

## 4. Project Structure

```
TransportSystem/
  src/
    Main.java
    Passenger.java        PassengerInterface.java
    Ticket.java           TicketInterface.java
    Payment.java          PaymentInterface.java
    Transport.java
    LandVehicle.java      WaterVehicle.java      AirVehicle.java
    Bus.java   Train.java   Ship.java   Boat.java
    Airplane.java   Helicopter.java
```

## 5. OOP Concepts Used

- **Encapsulation:** all fields are private and are read using public getter methods.
- **Inheritance:** Transport -> LandVehicle / WaterVehicle / AirVehicle -> Bus, Train, Ship, Boat, Airplane, Helicopter.
- **Polymorphism:** method overloading (`bookTicket()` and `bookTicket(String)`) and method overriding (`displayInfo()` in every vehicle class).
- **Abstraction:** three interfaces are used (PassengerInterface, TicketInterface, PaymentInterface).
- **Constructors:** parameterized constructors in Passenger, Ticket and Payment; default constructors in the vehicle classes.
- **Exception handling:** invalid input throws `IllegalArgumentException` and is handled with try-catch.
- **Upcasting and downcasting:** used in Main to store vehicles as Transport and to call their own methods.

## 6. Requirements

- Java JDK 8 or higher (JDK 11 or 17 is recommended).
- Visual Studio Code with the "Extension Pack for Java" installed (only needed for the VS Code method).

To check that Java is installed, open a terminal and type:

```
java -version
javac -version
```

## 7. Build and Execution Instructions

### Method A: Using Visual Studio Code

1. Extract the project zip file.
2. Open VS Code, click **File > Open Folder** and select the `TransportSystem` folder.
3. Open the `src` folder and open `Main.java`.
4. Click the **Run** button at the top right of the editor (or press `F5`).
5. The output will appear in the Terminal / Debug Console at the bottom.

### Method B: Using the command line

1. Open a terminal / command prompt and go to the `src` folder:

   ```
   cd TransportSystem/src
   ```

2. Compile all the files:

   ```
   javac *.java
   ```

3. Run the program:

   ```
   java Main
   ```

> Note: all the files are in the default package, so they must stay in the same folder when compiling.

## 8. Sample Output

```
===== Passenger 1 =====
Passenger ID: 1
Name: Rahim
Phone: 01700000000
Address: Dhaka
Ticket ID: 1
Destination: Chittagong
Fare: 0.0

===== Passenger 2 =====
Passenger ID: 2
Name: Karim
Phone: 01800000000
Address: Savar
Ticket ID: 2
Destination: Unknown
Fare: 0.0

===== Payment 1 =====
Payment of 500.0 made by Cash
Payment confirmed
Payment ID: 1
Amount: 500.0
Method: Cash
Status: Confirmed

===== Payment 2 =====
Payment of 1200.0 made by bKash
Payment confirmed
Payment ID: 2
Amount: 1200.0
Method: bKash
Status: Confirmed

===== Land Vehicle 1: Bus =====
Bus No: 0
Bus Name: null
Bus is dropping passengers

===== Land Vehicle 2: Train =====
Train No: 0
Speed: 0.0
Train has started

===== Water Vehicle 1: Ship =====
Ship No: 0
Name: null
Ship is sailing

===== Water Vehicle 2: Boat =====
Boat No: 0
Name: null

===== Air Vehicle 1: Airplane =====
Wing Type: null
Airplane Name: null
Airplane is taking off

===== Air Vehicle 2: Helicopter =====
Helicopter Name: null
Colour: null
Helicopter is taking off
```

## 9. Notes

- The vehicle classes do not have constructors or setters, so their fields show default values (`0` and `null`) in the output.
- The project does not take user input and does not use a database.
- Possible improvements: add constructors to the vehicle classes, calculate ticket fare, take input from the user and add a GUI.
