//0.Identity

public class Vehicle {

//1.1.List of Properties
    private String vehicleOwner;
    private String LicensePlate;
    private static final int Hourly_fee = 100;

//1.2.Constructor
    //The Constructor runs once at a time, and can create an object with "new" keyword
    public Vehicle(String carOwner,String LicensePlate) {
        if(carOwner == null || carOwner.isBlank()){
            throw new IllegalArgumentException("The name of the vehicle's owner must not be null or blank!!");
        }
        this.vehicleOwner = carOwner;
        if((LicensePlate == null || LicensePlate.isBlank())){
            throw new IllegalArgumentException("License plate must not be null or blank!!");
        }
        if(LicensePlate.length() != 7){
            throw new IllegalArgumentException("License is not 7 characters long!!");
        }  
        this.LicensePlate = LicensePlate;
    }

//2.2 Getter methods
    //The getter methods can access the Object's specific instance variable and returns its value; 
    public String getCarOwner_Name(){
        return vehicleOwner;
    }

    public String getLicensePlate() {
        return LicensePlate;
    }

    public int getHourly_fee() {
        return Hourly_fee;
    }

    //2.3 Setter methods
        //The setter methods can be used to change the content of object's specific instance fields into new one;
    public void setNewVehicleOwner(String newCarOwner) {
        if(newCarOwner == null || newCarOwner.isBlank()){
            throw new IllegalArgumentException("The name of the vehicle's owner must not be null or blank!!");
        }
        this.vehicleOwner = newCarOwner;
    }

    public void setNewLicensePlate(String newLicense){
        if((newLicense == null || newLicense.isBlank())){
            throw new IllegalArgumentException("License plate must not be null or blank!!");
        }
        if(newLicense.length() != 7){
            throw new IllegalArgumentException("License is not 7 characters long!!");
        }  
        this.LicensePlate = newLicense;
    }

    //2.5 Other Methods
    public int calculateTotalFee(int hours){
        
        if(hours <= 0){
            throw new IllegalArgumentException("Hours must be greater than 0!!");
        }

        return hours*Hourly_fee;
    }

    @Override 

    public String toString(){
        return " CarOwner ->" + vehicleOwner  + "\nLicense plate ->" + LicensePlate;
    }
}

