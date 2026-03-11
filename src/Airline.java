import java.util.List;

public class Airline {
    private String name;
    private String code;
    private List<Flight> flights;
    private List<Aircraft> aircrafts;

    public List<Flight> getFlights() { return flights; }
}
