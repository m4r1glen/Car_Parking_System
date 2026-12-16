// 0. Identity
public class Main {

    public static void main(String[] args) {

        // create the parking lot
        ParkingLot parkingLot = new ParkingLot("Central Parking", 50);

        // create sample vehicles
        Vehicle vehicle1 = new Vehicle("John Doe", "AB123CD", false);
        Vehicle vehicle2 = new Vehicle("Jane Doe", "AA456BB", true);
        Vehicle vehicle3 = new Vehicle("Alex Smith", "AC789DD", true);

        // register vehicles
        parkingLot.registerVehicle(vehicle1);
        parkingLot.registerVehicle(vehicle2);
        parkingLot.registerVehicle(vehicle3);

        // park sample vehicles
        parkingLot.parkVehicle(vehicle1.getLicensePlate());
        parkingLot.parkVehicle(vehicle2.getLicensePlate());

        // create the parking console
        ParkingConsole console = new ParkingConsole(parkingLot);

        // start the program
        console.run();
    }
}
