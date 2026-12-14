//0.0 Identity

public abstract class ParkingSession {

//1.1.List of Properties

    private final Vehicle vehicle;
    private final int spotNumber;
    private int hoursParked;
    private boolean completed;

//1.2.Constructor
    //The Constructor runs once at a time, and can create an object with "new" keyword
    public ParkingSession(Vehicle vehicle, int spotNumber, int hoursParked) {
        if(vehicle == null){
            throw new IllegalArgumentException("Vehicle must not be null!!");
        }
        this.vehicle = vehicle;
        if (spotNumber <= 0) {
            throw new IllegalArgumentException("Spot number must be positive!!");
        }
        this.spotNumber = spotNumber;
        if(hoursParked < 0){
            throw new IllegalArgumentException("Hours must not be negative!!");
        }
        this.hoursParked = hoursParked;
        this.completed = false;
    }

//2.2 Getter methods
    //The getter methods can access the Object's specific instance variable and returns its value; 
    public Vehicle getVehicle(){
        return vehicle;
    }

    public int getSpotNumber(){
        return spotNumber;
    }

    public int getHoursParked(){
        return hoursParked;
    }
    public boolean isCompleted(){
        return completed;
    }

//2.3 Setter methods
    //The setter methods can be used to change the content of object's specific instance fields into new one;
    public void setHoursParked(int newHoursParked) {
        if(completed) {
            throw new IllegalStateException("Session is already completed!!");
        }
        if (newHoursParked < 0){
            throw new IllegalArgumentException("Set hours must not be negative!!");
        }
        this.hoursParked = newHoursParked;
    }    

//2.5 Other Methods
    //The method marks the old session as completed and prevents it from being completed twice
    public void completeSession(){
        if(completed){
            throw new IllegalStateException("Session is already completed!!");
        }
        if (hoursParked <= 0) {
           throw new IllegalStateException("Parking duration must be greater than zero.");
        }
        this.completed = true;
    }

    public abstract int calculateFee();

}