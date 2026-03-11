import java.util.Date;

public class FlightInstance {
    private Date departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft;

    public FlightInstance(Date departureTime, String gate, FlightStatus status, Aircraft aircraft) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.status = status;
        this.aircraft = aircraft;
    }

    public FlightInstance() {
        this.departureTime = new Date();
        this.gate = "Default Gate";
        this.status = FlightStatus.SCHEDULED;
        this.aircraft = new Aircraft();
    }

    public boolean cancel() {
        this.status = FlightStatus.CANCELLED;
        return true;
    }

    public void updateStatus(FlightStatus status) {
        this.status = status;
    }
}