public class MemberSession extends ParkingSession {

    private static final int HOURLY_RATE = 80;
    private static final int DAILY_CAP_RATE = 800;

    public MemberSession(Vehicle vehicle, int spotNumber, int hoursParked) {
        super(vehicle, spotNumber, hoursParked);
    }

    @Override
    public int calculateFee() {
        int completeDays = getHoursParked() / 24;
        int remainingHours = getHoursParked() % 24;

        int completeDaysFee = completeDays * DAILY_CAP_RATE;

        int remainingHoursFee = Math.min(
                remainingHours * HOURLY_RATE,
                DAILY_CAP_RATE
        );

        return completeDaysFee + remainingHoursFee;
    }
}
