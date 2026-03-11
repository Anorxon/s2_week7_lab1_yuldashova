import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Date;


public class FlightReservation {
    private String reservationNumber;
    private FlightInstance flight;
    private Map<Passenger, FlightSeat> seatMap;
    private Date creationDate;
    private ReservationStatus status;
    public static FlightReservation fetchReservationDetails(String reservationNumber){
        return null;
    }
    public List<Passenger> getPassengers(){
        return new ArrayList<>();
    }
}
