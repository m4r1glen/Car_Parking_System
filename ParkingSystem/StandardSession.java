public class StandardSession extends ParkingSession {

    private static final int HOURLY_RATE = 100;

    public StandardSession(Vehicle vehicle, int spotNumber, int hoursParked) {
        super(vehicle, spotNumber, hoursParked);
    }

    @Override
    public int calculateFee() {
        return getHoursParked() * HOURLY_RATE;
    }
}
