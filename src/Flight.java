import java.util.List;

public class Flight {
    private String flightNumber;
    private Airport departure;
    private Airport arrival;
    private int durationInMinutes;
    private List<WeeklySchedule> weeklySchedules;
    private List<CustomSchedule> customSchedules;
    private List<FlightInstance> flightInstances;

    public Flight(String flightNumber, Airport departure, Airport arrival, int capacity, List<CustomSchedule> customSchedules, List<WeeklySchedule> weeklySchedules, List<FlightInstance> flightInstances) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.durationInMinutes = capacity;
        this.weeklySchedules = weeklySchedules;
        this.customSchedules = customSchedules;
        this.flightInstances =flightInstances;
    }

    public Flight() {}

    public String getFlightNumber() { return flightNumber; }
    public Airport getDeparture() { return departure; }
    public Airport getArrival() { return arrival; }


}
