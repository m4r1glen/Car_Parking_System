//0.Identity

public class Vehicle {

//1.1.List of Properties
    private String vehicleOwner;
    private final String licensePlate;
    private boolean isMember;

//1.2.Constructor
    //The Constructor runs once at a time, and can create an object with "new" keyword
    public Vehicle(String carOwner,String licensePlate,boolean isMember) {
        if(carOwner == null || carOwner.isBlank()){
            throw new IllegalArgumentException("The name of the vehicle's owner must not be null or blank!!");
        }
        this.vehicleOwner = carOwner.trim();
        if((licensePlate == null || licensePlate.isBlank())){
            throw new IllegalArgumentException("License plate must not be null or blank!!");
        }
        String normalizedPlate =licensePlate.replaceAll("\\s+","").toUpperCase() ;
        if(normalizedPlate.length() != 7){
            throw new IllegalArgumentException("License is not 7 characters long!!");
        }  
        this.licensePlate = normalizedPlate;
        this.isMember = isMember;
    }

//2.2 Getter methods
    //The getter methods can access the Object's specific instance variable and returns its value; 
    public String getCarOwner_Name(){
        return vehicleOwner;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean isMember() {
        return isMember;
    }

    //2.3 Setter methods
        //The setter methods can be used to change the content of object's specific instance fields into new one;
    public void setNewVehicleOwner(String newCarOwner) {
        if(newCarOwner == null || newCarOwner.isBlank()){
            throw new IllegalArgumentException("The name of the vehicle's owner must not be null or blank!!");
        }
        this.vehicleOwner = newCarOwner.trim();
    }

    public void setNewMemberStatus(boolean newMemberStatus){
        this.isMember = newMemberStatus;
    }
    //2.5 Other Methods
    
    @Override 
    public String toString(){
        return "CarOwner ->" + vehicleOwner  + "\nLicense plate ->" + licensePlate + "\nMembership Status ->" + isMember;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((licensePlate == null) ? 0 : licensePlate.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Vehicle other = (Vehicle) obj;
        if (licensePlate == null) {
            if (other.licensePlate != null)
                return false;
        } else if (!licensePlate.equals(other.licensePlate))
            return false;
        return true;
    }
}

