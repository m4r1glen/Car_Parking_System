# Intelligent Parking Management System

## Project overview

A Java console application for a commercial parking facility serving standard customers and members. The system manages parking allocation, reservations, customer-specific billing, waiting lists, maintenance and operational statistics.

The goal for Sprint 1 is an intermediate-level OOP application implemented using foundational Java concepts, with exactly **five domain classes**, one enum and two application classes. All data remains in memory.

## Sprint 1 functionality

- Register and search vehicles by unique license plate.
- Check vehicles in using automatic or manual parking spot allocation.
- Check vehicles out, calculate their fee and release their parking spot.
- Prevent duplicate active sessions and conflicting reservations.
- Allow members to reserve and cancel parking spots.
- Maintain a first-in, first-out waiting list for vehicles when no eligible space is available; offer the next available space to the next eligible vehicle.
- Temporarily disable and reopen unoccupied parking spaces for maintenance.
- Display a numbered parking layout and its four possible states.
- Keep completed parking sessions in memory.
- Report total revenue, occupancy, available spaces and average completed parking duration.

## Class architecture

### 1. Vehicle.java — existing, to be updated

Represents a registered vehicle and its membership status.

Fields:
- `private final String licensePlate`
- `private String vehicleOwner`
- `private boolean isMember`

Responsibilities:
- Validate owner and license plate at construction.
- Provide getters and validated updates for mutable properties.
- Implement `equals()` and `hashCode()` using a normalized, immutable license plate.
- Implement `toString()`.

Parking fee calculation belongs to parking sessions rather than this class.

### 2. ParkingSession.java — existing, to become abstract

Represents a vehicle's parking transaction.

Fields:
- `private final Vehicle vehicle`
- `private final int spotNumber`
- `private int hoursParked`
- `private boolean completed`

Responsibilities:
- Validate the vehicle, positive spot number and valid parking duration.
- Provide getters, validated duration updates and a controlled completion method.
- Prevent changes to a completed session.
- Declare `public abstract int calculateFee()`.
- Allow zero hours while active; require positive whole hours at checkout.

### 3. StandardSession.java — new

Extends `ParkingSession` and implements ordinary customer pricing.

- `private static final int HOURLY_RATE = 100`
- Constructor delegates to the superclass using `super()`.
- Overrides `calculateFee()` to charge 100 ALL per hour.

### 4. MemberSession.java — new

Extends `ParkingSession` and implements discounted customer pricing.

- `private static final int HOURLY_RATE = 80`
- `private static final int DAILY_LIMIT = 800`
- Constructor delegates to the superclass using `super()`.
- Overrides `calculateFee()` to charge 80 ALL per hour, capped at 800 ALL for each consecutive 24-hour block, including a cap on the remaining partial block.

| Duration | Standard | Member |
| --- | ---: | ---: |
| 1 hour | 100 ALL | 80 ALL |
| 5 hours | 500 ALL | 400 ALL |
| 10 hours | 1,000 ALL | 800 ALL |
| 24 hours | 2,400 ALL | 800 ALL |
| 30 hours | 3,000 ALL | 1,280 ALL |

Membership at check-in determines the session subclass. Later membership changes do not alter existing session pricing.

### 5. ParkingLot.java — existing, to be extended

Coordinates parking operations and owns the application's collections.

Proposed fields:

```java
private final String name;
private final int totalSpaces;
private final SpotStatus[] spots;
private final List<ParkingSession> activeSessions;
private final List<ParkingSession> parkingHistory;
private final List<Vehicle> registeredVehicles;
private final List<Vehicle> waitingList;
private final Vehicle[] reservations;
```

Use ArrayList implementations for the lists. The reservations array associates a reserved spot with its vehicle by index; no separate reservation class is necessary.

Proposed methods:

| Method | Responsibility |
| --- | --- |
| registerVehicle() | Register a unique vehicle |
| findVehicle() | Find a vehicle by license plate |
| findFreeSpot() | Locate an available spot |
| parkVehicle() | Assign an eligible spot and create the correct session subclass |
| checkoutVehicle() | Complete a session, calculate the fee, update history and release the spot |
| reserveSpot() | Reserve an available spot for an eligible member |
| cancelReservation() | Release a reservation |
| addToWaitingList() | Queue a vehicle once when no eligible space is available |
| getNextWaitingVehicle() | Identify the next eligible waiting vehicle |
| setMaintenance() | Disable an available spot or reopen a maintenance spot |
| getFreeSpaces() | Count available spots |
| getOccupancyRate() | Calculate occupied spots as a percentage of total capacity |
| getTotalRevenue() | Sum fees from completed sessions |
| getAverageDuration() | Calculate average completed parking duration |
| getParkingHistory() | Provide a read-only view or defensive copy of completed sessions |

The lot must keep session, reservation and spot states consistent. All spot numbers are validated, using 1-based numbers externally and 0-based array indices internally. Collections must not be exposed for external mutation.

### 6. SpotStatus.java — new enum

Defines parking spot states with associated display symbols.

| Constant | Symbol | Meaning |
| --- | --- | --- |
| AVAILABLE | A | Can be assigned or reserved |
| OCCUPIED | O | Has an active parking session |
| RESERVED | R | Held for a particular vehicle |
| MAINTENANCE | M | Temporarily unavailable |

The enum stores a private final symbol and exposes it through a getter.

### 7. ParkingConsole.java — new application class

Handles all input and output using Scanner. Displays a repeating menu, reads and validates user input, invokes ParkingLot operations and displays the results. Business rules remain in the domain classes.

Proposed menu:

```text
1. Register vehicle
2. Park vehicle
3. Checkout vehicle
4. Display parking layout
5. Search vehicle
6. Manage reservations
7. Manage waiting list
8. Manage maintenance
9. View parking history
10. View statistics
0. Exit
```

Read input using `nextLine()`, convert numeric values as needed and handle invalid input without terminating the menu.

### 8. Main.java — new application class

Application entry point. Creates a ParkingLot, initializes sample vehicles and sessions, and launches ParkingConsole.

## Class diagram

```mermaid
classDiagram
    Main ..> ParkingConsole : starts
    Main ..> ParkingLot : initializes
    ParkingConsole --> ParkingLot : delegates
    ParkingLot "1" o-- "0..*" Vehicle : registers
    ParkingLot "1" *-- "0..*" ParkingSession : manages
    ParkingLot --> SpotStatus : tracks
    ParkingSession --> Vehicle : records
    ParkingSession <|-- StandardSession
    ParkingSession <|-- MemberSession
    class ParkingSession {
        <<abstract>>
        +calculateFee() int
    }
    class SpotStatus {
        <<enumeration>>
        AVAILABLE
        OCCUPIED
        RESERVED
        MAINTENANCE
    }
```

## Business rules

- A license plate must identify one registered vehicle.
- A vehicle may not have multiple active sessions or multiple simultaneous reservations.
- Only a member can create a reservation. A reserved spot can only be occupied by the vehicle for which it was reserved.
- A vehicle checking in against its reservation converts the reservation into an active session.
- Occupied or reserved spots cannot be put under maintenance.
- Checkout moves a session from the active collection to history and releases the spot.
- Waiting list entries are unique; remove a vehicle when it successfully parks. The operator can cancel a waiting entry.
- Revenue includes completed sessions only. Average duration returns zero when no sessions have been completed.
- For Sprint 1, durations are entered manually in whole hours. Reservations do not use timestamps or automatic expiration.

## Sprint 1 requirements checklist

- [x] At least four domain classes (our design has exactly five).
- [x] Private fields and final immutable properties.
- [x] Validated constructors and necessary setters.
- [x] Abstract superclass and at least two subclasses with distinct behavior.
- [x] Polymorphic invocation of overridden fee calculation in a loop over parent-type sessions, without instanceof.
- [x] Encapsulated ownership of object collections and iteration using List.
- [x] Enum with associated values.
- [x] Identity-based equals() and hashCode().
- [x] Business rules involving multiple collaborating objects.
- [x] Console separated from business logic, with at least four meaningful menu actions and an exit option.
- [x] Invalid menu choices, numbers, spot numbers and durations handled without crashing in runtime checks.
- [x] Sample data available at startup.
- [x] Official PROJECT_CARD.md with team details and task distribution.
- [x] README.md with execution instructions, menu description, class diagram and AI usage disclosure.
- [x] Individual team commits.
- [ ] sprint-1 submission tag.

## Verification

Compilation with the Java 11 target succeeded. Runtime checks covered startup, registration and duplicate rejection, search, automatic and manual parking, checkout and both fee schedules, parking layout, reservation creation and cancellation, waiting list operations and offers, maintenance, history, statistics, invalid numeric input and exit. These checks were performed on source retrieved from GitHub with comments and formatting normalized and verified against the retrieved source. A fresh clone on the submission laptop should also be checked before tagging.

## Planned repository structure

```text
Car_Parking_System/
├── project.md
├── PROJECT_CARD.md
├── README.md
└── ParkingSystem/
    ├── Vehicle.java
    ├── ParkingSession.java
    ├── StandardSession.java
    ├── MemberSession.java
    ├── ParkingLot.java
    ├── SpotStatus.java
    ├── ParkingConsole.java
    └── Main.java
```

## Scope and implementation approach

Use classes, constructors, encapsulation, arrays, List/ArrayList, loops, conditions, enums, inheritance, abstraction, polymorphism and ordinary exception handling. No database, external libraries, streams, concurrency or graphical interface is needed for Sprint 1.

Sprint 2 may extend this system with real timestamps, file persistence, custom exceptions, automated tests and a graphical interface, subject to the official Sprint 2 brief.

This document records the implementation plan and the current Sprint 1 checklist. Compilation targeting Java 11 and runtime checks of all ten menu options passed. The Sprint 1 submission tag remains pending. Pricing and business rules are project-specific design choices, not course-mandated values. The official project card and README remain separate submission deliverables.

Course reference: [Official Sprint 1 requirements](https://evisp.github.io/java-oop-course/projects/sprint-1/).
