public class FlightSeat extends Seat {
    private double fare;

    public FlightSeat(String seatNumber, SeatType type, SeatClass sClass, double fare) {
        super(seatNumber, type, sClass);
        this.fare = fare;
    }

    public FlightSeat() {
        super("Default", SeatType.REGULAR, SeatClass.ECONOMY);
        this.fare = 0.0;
    }

    public double getFare() { return fare; }
}
