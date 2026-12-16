import java.util.Scanner;

// 0. Identity
public class ParkingConsole {

    // 1. List of properties
    private final ParkingLot parkingLot;
    private final Scanner scanner;

    // 2. Constructor
    public ParkingConsole(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
        this.scanner = new Scanner(System.in);
    }

    // read user input
    private String read(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private int number(String message) {
        return Integer.parseInt(read(message));
    }

    // display operation result
    private void result(boolean success) {
        if (success) System.out.println("Successful");
        else System.out.println("Failed");
    }

    // offer parking to waiting vehicle
    private void offerNextVehicle() {
        Vehicle vehicle = parkingLot.getNextWaitingVehicle();
        if (vehicle != null) {
            System.out.println("Next vehicle: " + vehicle.getLicensePlate());
            if (read("Park? (yes/no): ").equalsIgnoreCase("yes"))
                result(parkingLot.parkVehicle(vehicle.getLicensePlate()));
        } else {
            System.out.println("No eligible waiting vehicle");
        }
    }

    // start the program
    public void run() {
        System.out.println("Welcome to " + parkingLot.getName());
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1. Register vehicle\n2. Park vehicle"
                    + "\n3. Checkout\n4. Parking layout\n5. Search vehicle"
                    + "\n6. Reservations\n7. Waiting list\n8. Maintenance"
                    + "\n9. History\n10. Statistics\n0. Exit");

            try {
                choice = number("Select option: ");

                switch (choice) {
                    case 1: {
                        String owner = read("Owner: ");
                        String plate = read("Plate: ");
                        String member = read("Member (yes/no): ");
                        if (!member.equalsIgnoreCase("yes") && !member.equalsIgnoreCase("no")) {
                            System.out.println("Invalid membership");
                            break;
                        }
                        Vehicle vehicle = new Vehicle(owner, plate, member.equalsIgnoreCase("yes"));
                        result(parkingLot.registerVehicle(vehicle));
                        break;
                    }
                    case 2: {
                        String plate = read("Plate: ");
                        int spot = number("Spot (0 for automatic): ");
                        if (spot == 0) result(parkingLot.parkVehicle(plate));
                        else result(parkingLot.parkVehicle(plate, spot));
                        break;
                    }
                    case 3: {
                        int fee = parkingLot.checkoutVehicle(read("Plate: "), number("Hours: "));
                        if (fee == -1) System.out.println("No active session");
                        else {
                            System.out.println("Fee: " + fee + " ALL");
                            offerNextVehicle();
                        }
                        break;
                    }
                    case 4:
                        System.out.println("A = Available, O = Occupied, R = Reserved, M = Maintenance");
                        System.out.println(parkingLot.getParkingLayout());
                        break;
                    case 5: {
                        Vehicle vehicle = parkingLot.findVehicle(read("Plate: "));
                        if (vehicle == null) System.out.println("Vehicle not found");
                        else System.out.println(vehicle);
                        break;
                    }
                    case 6: {
                        int option = number("1. Reserve | 2. Cancel: ");
                        if (option == 1)
                            result(parkingLot.reserveSpot(read("Plate: "), number("Spot: ")));
                        else if (option == 2) {
                            boolean cancelled = parkingLot.cancelReservation(read("Plate: "));
                            result(cancelled);
                            if (cancelled) offerNextVehicle();
                        } else System.out.println("Invalid option");
                        break;
                    }
                    case 7: {
                        int option = number("1. Add | 2. Remove | 3. Show | 4. Offer: ");
                        if (option == 1) result(parkingLot.addToWaitingList(read("Plate: ")));
                        else if (option == 2) result(parkingLot.removeFromWaitingList(read("Plate: ")));
                        else if (option == 3) System.out.println(parkingLot.getWaitingList());
                        else if (option == 4) offerNextVehicle();
                        else System.out.println("Invalid option");
                        break;
                    }
                    case 8: {
                        int option = number("1. Disable | 2. Reopen: ");
                        if (option == 1) result(parkingLot.setMaintenance(number("Spot: "), true));
                        else if (option == 2) {
                            boolean reopened = parkingLot.setMaintenance(number("Spot: "), false);
                            result(reopened);
                            if (reopened) offerNextVehicle();
                        } else System.out.println("Invalid option");
                        break;
                    }
                    case 9:
                        for (ParkingSession session : parkingLot.getParkingHistory())
                            System.out.println(session.getVehicle().getLicensePlate()
                                    + " | Spot: " + session.getSpotNumber()
                                    + " | Hours: " + session.getHoursParked()
                                    + " | Fee: " + session.calculateFee() + " ALL");
                        break;
                    case 10:
                        System.out.println("Total spaces: " + parkingLot.getTotalSpaces());
                        System.out.println("Free spaces: " + parkingLot.getFreeSpaces());
                        System.out.println("Occupancy: " + parkingLot.getOccupancyRate() + "%");
                        System.out.println("Revenue: " + parkingLot.getTotalRevenue() + " ALL");
                        System.out.println("Average hours: " + parkingLot.getAverageDuration());
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}
