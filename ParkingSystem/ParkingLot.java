import java.util.List;
import java.util.ArrayList;

// 0. Identity
public class ParkingLot {

    // 1. List of properties
    private final String name;
    private final int totalSpaces;
    private final SpotStatus[] spots;
    private final List<Vehicle> registeredVehicles;
    private final List<ParkingSession> activeSessions;
    private final List<ParkingSession> parkingHistory;
    private final List<Vehicle> waitingList;
    private final Vehicle[] reservations;

    // 2. Constructor
    public ParkingLot(String parking, int totalSpace) {
        // check if value is valid for ParkingLot
        if (totalSpace <= 0) {
            throw new IllegalArgumentException("Parking capacity must be positive");
        }

        if (parking == null || parking.isBlank()) {
            throw new IllegalArgumentException("Parking cannot be null or blank. Assign a value to parking");
        }

        this.registeredVehicles = new ArrayList<Vehicle>();
        this.name = parking;
        this.totalSpaces = totalSpace;
        this.spots = new SpotStatus[totalSpaces];
        this.activeSessions = new ArrayList<ParkingSession>();
        this.parkingHistory = new ArrayList<ParkingSession>();
        this.waitingList = new ArrayList<Vehicle>();
        this.reservations = new Vehicle[totalSpaces];

        for (int i = 0; i < spots.length; i++) {
            spots[i] = SpotStatus.AVAILABLE;
        }
    }

    // 2.2 Get
    public String getName() {
        return this.name;
    }

    public int getTotalSpaces() {
        return this.totalSpaces;
    }

    public int getFreeSpaces() {
        int freeSpaces = 0;

        for (int i = 0; i < spots.length; i++) {
            if (spots[i] == SpotStatus.AVAILABLE) {
                freeSpaces++;
            }
        }

        return freeSpaces;
    }

    public boolean isSpotOccupied(int spotNumber) {
        // check if parking space number is valid
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        // check if space is occupied
        if (spots[spotNumber - 1] == SpotStatus.OCCUPIED) {
            return true;
        } else {
            return false;
        }
    }

    // change a free spot to occupied
    private boolean occupySpot(int spotNumber) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        if (spots[spotNumber - 1] != SpotStatus.AVAILABLE) {
            return false;
        } else {
            spots[spotNumber - 1] = SpotStatus.OCCUPIED;
            return true;
        }
    }

    // change occupied spot to free spot
    private boolean freeSpot(int spotNumber) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        if (isSpotOccupied(spotNumber) == false) {
            return false;
        } else {
            spots[spotNumber - 1] = SpotStatus.AVAILABLE;
            return true;
        }
    }

    // find the first available parking space
    public int findFreeSpot() {
        for (int i = 0; i < spots.length; i++) {
            if (spots[i] == SpotStatus.AVAILABLE) {
                return i + 1;
            }
        }

        return -1;
    }

    // register a new vehicle
    public boolean registerVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        if (registeredVehicles.contains(vehicle)) {
            return false;
        }

        registeredVehicles.add(vehicle);
        return true;
    }

    // find a registered vehicle by license plate
    public Vehicle findVehicle(String plate) {
        if (plate == null || plate.isBlank()) {
            return null;
        }

        plate = plate.replaceAll("\\s+", "").toUpperCase();

        for (Vehicle vehicle : registeredVehicles) {
            if (vehicle.getLicensePlate().equals(plate)) {
                return vehicle;
            }
        }

        return null;
    }

    // find the active parking session of a vehicle
    private ParkingSession findActiveSession(Vehicle vehicle) {
        for (ParkingSession session : activeSessions) {
            if (session.getVehicle().equals(vehicle)) {
                return session;
            }
        }

        return null;
    }

    // find the reserved parking space of a vehicle
    private int findReservation(Vehicle vehicle) {
        for (int i = 0; i < reservations.length; i++) {
            if (vehicle.equals(reservations[i])) {
                return i + 1;
            }
        }

        return -1;
    }

    // automatically find a parking space for the vehicle
    public boolean parkVehicle(String plate) {
        Vehicle vehicle = findVehicle(plate);

        if (vehicle == null) {
            return false;
        }

        int spotNumber = findReservation(vehicle);

        if (spotNumber == -1) {
            spotNumber = findFreeSpot();
        }

        if (spotNumber == -1) {
            return false;
        }

        return parkVehicle(plate, spotNumber);
    }

    // park a vehicle in a specific parking space
    public boolean parkVehicle(String plate, int spotNumber) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        Vehicle vehicle = findVehicle(plate);

        // check if vehicle is registered
        if (vehicle == null) {
            return false;
        }

        // check if vehicle is already parked
        if (findActiveSession(vehicle) != null) {
            return false;
        }

        int reservedSpot = findReservation(vehicle);

        // check if vehicle has another reserved space
        if (reservedSpot != -1 && reservedSpot != spotNumber) {
            return false;
        }

        // check if the selected parking space can be used
        if (spots[spotNumber - 1] != SpotStatus.AVAILABLE) {
            if (spots[spotNumber - 1] != SpotStatus.RESERVED ||
                    reservedSpot != spotNumber) {
                return false;
            }
        }

        ParkingSession session;

        // create a parking session based on membership status
        if (vehicle.isMember() == true) {
            session = new MemberSession(vehicle, spotNumber, 0);
        } else {
            session = new StandardSession(vehicle, spotNumber, 0);
        }

        // change parking status and remove reservation
        if (spots[spotNumber - 1] == SpotStatus.AVAILABLE) {
            occupySpot(spotNumber);
        } else {
            spots[spotNumber - 1] = SpotStatus.OCCUPIED;
        }

        reservations[spotNumber - 1] = null;

        // add the session to the active sessions list
        activeSessions.add(session);

        // remove vehicle from waiting list if it exists
        waitingList.remove(vehicle);

        return true;
    }

    // check out a vehicle and calculate the parking fee
    public int checkoutVehicle(String plate, int hoursParked) {
        if (hoursParked <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }

        Vehicle vehicle = findVehicle(plate);

        if (vehicle == null) {
            return -1;
        }

        ParkingSession session = findActiveSession(vehicle);

        // check if vehicle has an active session
        if (session == null) {
            return -1;
        }

        // update parking duration and complete the session
        session.setHoursParked(hoursParked);
        session.completeSession();

        // calculate the parking fee
        int fee = session.calculateFee();

        // release the occupied parking space
        freeSpot(session.getSpotNumber());

        // move the session from active sessions to parking history
        activeSessions.remove(session);
        parkingHistory.add(session);

        return fee;
    }

    // reserve a parking space for a member
    public boolean reserveSpot(String plate, int spotNumber) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        Vehicle vehicle = findVehicle(plate);

        if (vehicle == null) {
            return false;
        }

        // only members can reserve parking spaces
        if (vehicle.isMember() == false) {
            return false;
        }

        // check if vehicle is already parked
        if (findActiveSession(vehicle) != null) {
            return false;
        }

        // check if vehicle already has a reservation
        if (findReservation(vehicle) != -1) {
            return false;
        }

        // check if parking space is available
        if (spots[spotNumber - 1] != SpotStatus.AVAILABLE) {
            return false;
        }

        spots[spotNumber - 1] = SpotStatus.RESERVED;
        reservations[spotNumber - 1] = vehicle;

        return true;
    }

    // cancel an existing reservation
    public boolean cancelReservation(String plate) {
        Vehicle vehicle = findVehicle(plate);

        if (vehicle == null) {
            return false;
        }

        int spotNumber = findReservation(vehicle);

        if (spotNumber == -1) {
            return false;
        }

        // remove reservation and make parking space available
        reservations[spotNumber - 1] = null;
        spots[spotNumber - 1] = SpotStatus.AVAILABLE;

        return true;
    }

    // add a vehicle to the waiting list
    public boolean addToWaitingList(String plate) {
        Vehicle vehicle = findVehicle(plate);

        if (vehicle == null) {
            return false;
        }

        // check if vehicle is already parked
        if (findActiveSession(vehicle) != null) {
            return false;
        }

        // check if vehicle is already on the waiting list
        if (waitingList.contains(vehicle)) {
            return false;
        }

        // check if a parking space is already available
        if (findFreeSpot() != -1 || findReservation(vehicle) != -1) {
            return false;
        }

        waitingList.add(vehicle);

        return true;
    }

    // find the next eligible vehicle on the waiting list
    public Vehicle getNextWaitingVehicle() {
        for (Vehicle vehicle : waitingList) {
            if (findActiveSession(vehicle) == null) {
                if (findFreeSpot() != -1 || findReservation(vehicle) != -1) {
                    return vehicle;
                }
            }
        }

        return null;
    }

    // remove a vehicle from the waiting list
    public boolean removeFromWaitingList(String plate) {
        Vehicle vehicle = findVehicle(plate);

        if (vehicle == null) {
            return false;
        }

        return waitingList.remove(vehicle);
    }

    // get a copy of the waiting list
    public List<Vehicle> getWaitingList() {
        return new ArrayList<Vehicle>(waitingList);
    }

    // disable or reopen a parking space for maintenance
    public boolean setMaintenance(int spotNumber, boolean maintenance) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        if (maintenance == true) {

            // only available parking spaces can enter maintenance
            if (spots[spotNumber - 1] != SpotStatus.AVAILABLE) {
                return false;
            }

            spots[spotNumber - 1] = SpotStatus.MAINTENANCE;
            return true;

        } else {

            // check if parking space is under maintenance
            if (spots[spotNumber - 1] != SpotStatus.MAINTENANCE) {
                return false;
            }

            spots[spotNumber - 1] = SpotStatus.AVAILABLE;
            return true;
        }
    }

    // get the parking layout
    public String getParkingLayout() {
        String layout = "";

        for (int i = 0; i < spots.length; i++) {
            layout = layout + (i + 1) + ": " + spots[i].getSymbol() + "\n";
        }

        return layout;
    }

    // calculate the percentage of occupied parking spaces
    public double getOccupancyRate() {
        int occupiedSpaces = 0;

        for (int i = 0; i < spots.length; i++) {
            if (spots[i] == SpotStatus.OCCUPIED) {
                occupiedSpaces++;
            }
        }

        return (double) occupiedSpaces / totalSpaces * 100;
    }

    // calculate total revenue from completed parking sessions
    public int getTotalRevenue() {
        int totalRevenue = 0;

        for (ParkingSession session : parkingHistory) {
            totalRevenue = totalRevenue + session.calculateFee();
        }

        return totalRevenue;
    }

    // calculate the average duration of completed parking sessions
    public double getAverageDuration() {
        if (parkingHistory.isEmpty()) {
            return 0;
        }

        int totalHours = 0;

        for (ParkingSession session : parkingHistory) {
            totalHours = totalHours + session.getHoursParked();
        }

        return (double) totalHours / parkingHistory.size();
    }

    // get a copy of the completed parking sessions
    public List<ParkingSession> getParkingHistory() {
        return new ArrayList<ParkingSession>(parkingHistory);
    }
}