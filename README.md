# Intelligent Parking Management System

## Project Description

The Intelligent Parking Management System is a Java console application designed to manage a commercial parking facility.

The application allows parking operators to register vehicles, allocate parking spaces, calculate parking fees, manage reservations and waiting lists, and monitor parking statistics.

The project demonstrates fundamental Object-Oriented Programming (OOP) concepts in Java.

## Team Members

| Name | GitHub | Responsibilities |
|---|---|---|
| Mariglen Allushi | [@m4r1glen](https://github.com/m4r1glen) | [ParkingLot.java](ParkingSystem/ParkingLot.java), [SpotStatus.java](ParkingSystem/SpotStatus.java) |
| Aljoni Gjata | [@47J0N1](https://github.com/47J0N1) | [Vehicle.java](ParkingSystem/Vehicle.java), [ParkingSession.java](ParkingSystem/ParkingSession.java), [StandardSession.java](ParkingSystem/StandardSession.java), [MemberSession.java](ParkingSystem/MemberSession.java) |
| Elkida Luzi | [@0k1da](https://github.com/0k1da) | [Main.java](ParkingSystem/Main.java), [ParkingConsole.java](ParkingSystem/ParkingConsole.java) |

## Features

- Vehicle registration and search by license plate.
- Automatic and manual parking space allocation.
- Vehicle checkout and parking fee calculation.
- Parking reservations for members.
- Waiting list management.
- Parking space maintenance.
- Parking layout visualization.
- Completed parking session history.
- Parking occupancy and revenue statistics.
- Invalid input handling.

## Project Structure

```text
Car_Parking_System/
├── ParkingSystem/
│   ├── Main.java
│   ├── ParkingConsole.java
│   ├── ParkingLot.java
│   ├── SpotStatus.java
│   ├── Vehicle.java
│   ├── ParkingSession.java
│   ├── StandardSession.java
│   └── MemberSession.java
├── PROJECT_CARD.md
├── project.md
└── README.md
```

## How to Run

**Requirements:** Java JDK 11 or newer.

1. Clone the repository:

```bash
git clone https://github.com/m4r1glen/Car_Parking_System.git
```

2. Navigate to the source directory:

```bash
cd Car_Parking_System/ParkingSystem
```

3. Compile the Java files:

```bash
javac *.java
```

If the wildcard is not supported in PowerShell:

```powershell
javac (Get-ChildItem -Filter *.java).Name
```

4. Run the application:

```bash
java -cp . Main
```

The application starts with 50 parking spaces, three registered vehicles and two active parking sessions.

## Menu Options

| Option | Operation |
|---|---|
| 1 | Register vehicle |
| 2 | Park vehicle |
| 3 | Checkout vehicle |
| 4 | Display parking layout |
| 5 | Search vehicle |
| 6 | Manage reservations |
| 7 | Manage waiting list |
| 8 | Manage maintenance |
| 9 | View parking history |
| 10 | View statistics |
| 0 | Exit |

## Parking Rates

| Customer Type | Hourly Rate | Daily Limit |
|---|---:|---:|
| Standard | 100 ALL | No limit |
| Member | 80 ALL | 800 ALL per 24-hour block |

Members receive a discounted hourly rate and a maximum charge of 800 ALL for each 24-hour block, including partial blocks.

Parking duration is entered manually in whole hours during checkout.

### Fee Calculation Examples

| Duration | Standard | Member |
|---|---:|---:|
| 1 hour | 100 ALL | 80 ALL |
| 5 hours | 500 ALL | 400 ALL |
| 10 hours | 1,000 ALL | 800 ALL |
| 24 hours | 2,400 ALL | 800 ALL |
| 30 hours | 3,000 ALL | 1,280 ALL |

## Parking Space Status

| Symbol | Status | Description |
|---|---|---|
| A | AVAILABLE | Space is available for parking. |
| O | OCCUPIED | Space is occupied by a vehicle. |
| R | RESERVED | Space is reserved for a member. |
| M | MAINTENANCE | Space is temporarily unavailable. |

## Class Responsibilities

| Class | Responsibility |
|---|---|
| [`Main`](ParkingSystem/Main.java) | Initializes the parking lot, creates sample data and starts the application. |
| [`ParkingConsole`](ParkingSystem/ParkingConsole.java) | Handles user input, displays the menu and communicates with ParkingLot. |
| [`ParkingLot`](ParkingSystem/ParkingLot.java) | Manages vehicles, parking spaces, sessions, reservations, waiting lists and statistics. |
| [`SpotStatus`](ParkingSystem/SpotStatus.java) | Defines parking space states and their associated display symbols. |
| [`Vehicle`](ParkingSystem/Vehicle.java) | Stores vehicle owner, license plate and membership information. |
| [`ParkingSession`](ParkingSystem/ParkingSession.java) | Abstract class representing a parking transaction. |
| [`StandardSession`](ParkingSystem/StandardSession.java) | Calculates parking fees for standard customers. |
| [`MemberSession`](ParkingSystem/MemberSession.java) | Calculates discounted parking fees for members. |

## Class Diagram

The diagram shows the main relationships, fields and selected methods. Some methods and secondary dependencies are omitted for readability.

```mermaid
classDiagram
    Main ..> ParkingConsole : starts
    Main ..> ParkingLot : creates
    Main ..> Vehicle : creates

    ParkingConsole --> ParkingLot : uses
    ParkingLot "1" o-- "0..*" Vehicle : registers
    ParkingLot "1" *-- "0..*" ParkingSession : manages
    ParkingLot --> SpotStatus : tracks

    ParkingSession --> Vehicle : references
    ParkingSession <|-- StandardSession
    ParkingSession <|-- MemberSession

    class Main {
        +main(String[] args) void$
    }

    class ParkingConsole {
        -ParkingLot parkingLot
        -Scanner scanner
        +run() void
    }

    class ParkingLot {
        -String name
        -int totalSpaces
        -SpotStatus[] spots
        -List~Vehicle~ registeredVehicles
        -List~ParkingSession~ activeSessions
        -List~ParkingSession~ parkingHistory
        -List~Vehicle~ waitingList
        -Vehicle[] reservations
        +registerVehicle(Vehicle vehicle) boolean
        +findVehicle(String plate) Vehicle
        +parkVehicle(String plate) boolean
        +parkVehicle(String plate, int spotNumber) boolean
        +checkoutVehicle(String plate, int hoursParked) int
        +reserveSpot(String plate, int spotNumber) boolean
        +getTotalRevenue() int
    }

    class Vehicle {
        -String vehicleOwner
        -String licensePlate
        -boolean isMember
        +getLicensePlate() String
        +isMember() boolean
        +equals(Object obj) boolean
        +hashCode() int
    }

    class ParkingSession {
        <<abstract>>
        -Vehicle vehicle
        -int spotNumber
        -int hoursParked
        -boolean completed
        +completeSession() void
        +calculateFee() int*
    }

    class StandardSession {
        -int HOURLY_RATE$
        +calculateFee() int
    }

    class MemberSession {
        -int HOURLY_RATE$
        -int DAILY_CAP_RATE$
        +calculateFee() int
    }

    class SpotStatus {
        <<enumeration>>
        AVAILABLE
        OCCUPIED
        RESERVED
        MAINTENANCE
        -char symbol
        +getSymbol() char
    }
```

## Object-Oriented Programming Concepts

### Encapsulation

Class properties are declared private and accessed through public methods. Validation prevents invalid object states and protects parking data from uncontrolled modification.

### Inheritance

`StandardSession` and `MemberSession` extend the `ParkingSession` class and inherit its common properties and methods.

### Abstraction

`ParkingSession` is an abstract class that defines the common structure of parking transactions and declares the abstract `calculateFee()` method.

### Polymorphism

Both session subclasses implement their own version of `calculateFee()`. Parking fees and total revenue are calculated using the parent type without checking the specific subclass.

### Composition and Aggregation

`ParkingLot` manages parking sessions, parking spaces and registered vehicles. These objects collaborate to perform parking operations.

### Collections

Arrays and ArrayLists are used to manage parking spaces, registered vehicles, active sessions, parking history and waiting list entries.

### Enumeration

`SpotStatus` defines the four possible parking space states, with an associated character for each state.

### Object Equality

The `Vehicle` class overrides `equals()` and `hashCode()` using the normalized license plate to identify vehicles and prevent duplicate registrations.

### Single Responsibility

Each class has a specific responsibility. The console handles user interaction, while the domain classes manage the business logic.

## AI Usage Disclosure

### Mariglen Allushi

During the development of `ParkingLot.java` and `SpotStatus.java`, I used AI as a learning and guidance tool.

I asked AI to explain Java concepts step by step and provide examples from different applications. I then applied these concepts to our project by writing my own implementation.

AI reviewed my code, identified mistakes and explained why they occurred. Based on these explanations, I worked on correcting my code and improving my understanding.

The purpose of using AI was to develop my Java programming skills, understand Object-Oriented Programming concepts and improve my problem-solving abilities by learning from my mistakes.

### Aljoni Gjata

I independently designed and implemented `Vehicle.java`, `ParkingSession.java`, `StandardSession.java` and `MemberSession.java`.

During development, I used AI as a support tool to review my code, help identify errors and explain Java concepts or methods when It was really needed. I also used the explanations and feedback to understand the issues and make the corrections myself.

The implementation, code decisions and final changes in these classes are my own idea. AI was used for guidance and error checking, not to write these classes for me.

### Elkida Luzi
I used AI as a source of guidance when I needed help or clarification. I used its suggestions to guide my decisions, but I completed most of my contribution to the project myself.

### Project-level AI assistance

AI also generated the final versions of `Main.java` and `ParkingConsole.java` that were incorporated into the repository, and assisted with drafting the README and UML class diagram. The individual statements above describe each member's reported use of AI.

## Current Limitations

- Data is stored in memory and is lost when the application closes.
- Parking duration is entered manually.
- Reservations do not have automatic expiration.
- The application uses a console-based interface.

## Future Improvements (Sprint 2)

- Persistent data storage.
- Automatic arrival and departure timestamps.
- Custom exceptions.
- Automated testing.
- Graphical user interface.

## Course

Object-Oriented Programming with Java

Metropolitan University of Tirana

Academic Year 2026/2027

Sprint 1 Project
