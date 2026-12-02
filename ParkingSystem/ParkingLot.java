
// 0. Identity
public class ParkingLot {
    // 1. List of properties
    private String parking;
    private int totalSpaces;
    private boolean[] occupied;
    
    // 2. Constructor
    public ParkingLot(String parking, int totalSpace) {
        // check if value is valid for ParkingLot
        if (totalSpace <= 0) {
            throw new IllegalArgumentException("Parking capacity must be positive");
        }

        this.parking = parking;
        this.totalSpaces = totalSpace;
        this.occupied = new boolean[totalSpaces];
    }

    // 2.2 Get
    public String getParking() {
        return this.parking;
    }

    public int getTotalSpaces() {
        return this.totalSpaces;
    }

    public int getFreeSpaces() {
        int freeSpaces = 0;
        for (int i = 0; i < occupied.length; i++) {
            if (occupied[i] == false) {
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
        if (occupied[spotNumber - 1] == true) {
            return true;
        } else {
            return false;
        }
    }

    // change a free spot to occupied
    public boolean occupySpot(int spotNumber) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        if (isSpotOccupied(spotNumber) == true) {
            return false;
        } else {
            occupied[spotNumber - 1] = true;
            return true;
        }
    }

    // change occupied spot to free spot
    public boolean freeSpot(int spotNumber) {
        if (spotNumber < 1 || spotNumber > totalSpaces) {
            throw new IllegalArgumentException("Invalid parking space number");
        }

        if (isSpotOccupied(spotNumber) == false) {
            return false;
        } else {
            occupied[spotNumber - 1] = false;
            return true;
        }
    }
}