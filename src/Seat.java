public class Seat {
    private String seatNumber;
    private SeatType type;
    private SeatClass seat_class;

    public Seat(String seatNumber, SeatType type, SeatClass seat_class) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.seat_class = seat_class;
    }

    public SeatType getSeatType(){
        return type;
    }
}
