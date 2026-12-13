public class ParkingConsole {
    private ParkingLot parkingLot;
    
    public ParkingConsole(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }
    public void run () {
        System.out.println("Welcome to " + parkingLot.getParking());
    }
}