public class Main {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot("Central Parking", 50);
        ParkingConsole console = new ParkingConsole(parkingLot);
        console.run();
        parkingLot.occupySpot(1);
        System.out.println("After parking: " + parkingLot.getFreeSpaces());
        Vehicle vehicle = new Vehicle("Jhon Doe", "AB123CD");
        System.out.println(vehicle.getLicensePlate());
    }
}