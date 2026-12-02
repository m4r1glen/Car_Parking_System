//0.0 Identity

public class ParkingSession {

//1.1.List of Properties

    private Vehicle vehicle;
    private int spotNumber;
    private int hoursParked;

//1.2.Constructor
    //The Constructor runs once at a time, and can create an object with "new" keyword
    public ParkingSession(Vehicle vehicle, int spotNumber, int hoursParked) {
        this.vehicle = vehicle;
        this.spotNumber = spotNumber;
        this.hoursParked = hoursParked;
    }

//2.2 Getter methods
    //The getter methods can access the Object's specific instance variable and returns its value; 
    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public int getHoursParked() {
        return hoursParked;
    }

//2.3 Setter methods
    //The setter methods can be used to change the content of object's specific instance fields into new one;
    public void setSpotNumber(int spotNumber) {
        this.spotNumber = spotNumber;
    }

    public void setHoursParked(int hoursParked) {
        this.hoursParked = hoursParked;
    }

//2.5 Other Methods

    public int getFee() {
        return vehicle.calculateTotalFee(hoursParked);
    }
}