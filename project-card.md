# Project card

## Team

Team name: Intelligent Parking (proposed)

| Name | GitHub username |
|------|-----------------|
| [Full name to confirm] | m4r1glen |
| Aljoni Gjata | [GitHub username to confirm] |
| Elkida Luzi | [GitHub username to confirm] |

Repository: https://github.com/m4r1glen/Car_Parking_System

## The idea

**What the program does, in two sentences:**  
The Intelligent Parking Management System manages vehicle entry and checkout, automatic or manual spot allocation, member reservations, waiting lists and maintenance. It calculates parking charges according to customer membership and provides parking history, availability and revenue statistics.

**Who uses it, and what they want to get done:**  
Commercial parking facility staff use the program to assign spaces, prevent conflicting bookings, charge customers correctly and monitor the facility's daily operations.

## Classes

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| `Vehicle` | Stores a vehicle's unique license plate, owner and membership status. |
| `ParkingSession` (abstract) | Represents a parking transaction, its assigned spot, duration, completion state and fee calculation contract. |
| `StandardSession` | Calculates regular parking charges at 100 ALL per hour without a daily cap. |
| `MemberSession` | Calculates member parking charges at 80 ALL per hour with an 800 ALL cap per 24-hour block. |
| `ParkingLot` | Owns the parking facility's state and coordinates allocation, reservations, waiting lists, checkout and statistics. |

## Relationships

- **Hierarchy:** Abstract class `ParkingSession` with subclasses `StandardSession` and `MemberSession`. Both override `calculateFee()`: standard sessions use a flat hourly rate, while member sessions apply a discounted rate and a cap for each 24-hour block, including the remaining partial block. Revenue is calculated by invoking this method on each completed session in a list of the parent type.
- **Owns a list:** `ParkingLot` privately owns lists of active and completed `ParkingSession` objects, registered `Vehicle` objects and waiting vehicles; only the lot modifies those lists.
- **Enum:** `SpotStatus` with constants `AVAILABLE`, `OCCUPIED`, `RESERVED` and `MAINTENANCE`, each carrying a display symbol (A, O, R and M respectively).

## Menu

1. Register a vehicle.
2. Park a vehicle (automatic or manual spot selection).
3. Check out a vehicle and calculate its parking fee.
4. Display the parking layout and availability.
5. Search for a vehicle by license plate.
6. Create or cancel a member reservation.
7. Manage the waiting list.
8. Disable or reopen a parking space for maintenance.
9. View completed parking sessions.
10. View revenue, occupancy and average parking duration.
0. Exit.

## Sprint 2

The finished application will record actual arrival and departure times, persist parking data, introduce custom exceptions and automated tests, and provide a graphical interface instead of the console.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| m4r1glen | `ParkingLot` and `SpotStatus`: allocation, spot state and collection management. |
| Aljoni Gjata | `Vehicle` and `ParkingSession`: identity, validation and shared session behavior (proposed). |
| Elkida Luzi | `StandardSession` and `MemberSession`: fee calculation and polymorphism (proposed). |

All three members will integrate the console and startup sample data after their initial classes are ready.

> The team name, remaining name and GitHub usernames, and initial task assignments must be confirmed before submission. The detailed implementation plan is in [project.md](project.md).
