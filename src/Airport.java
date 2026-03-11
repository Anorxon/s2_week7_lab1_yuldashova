import java.util.List;

public class Airport {
    private String name;
    private Address address;
    private String code;

    public Airport(String name, Address address, String code) {
        this.name = name;
        this.address = address;
        this.code = code;
    }

    public List<Flight> getFlights(){
        return null;
        //return new ArrayList<>();
    }
}
