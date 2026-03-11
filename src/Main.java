import java.util.ArrayList;
import java.util.Date;

public class Main {
    public static void main(String[] args){
        Airport lax = new Airport("Los Angeles International", new Address("1 World Way", "Los Angeles", "California", "90045", "USA"), "LAX");
        Airport jfk = new Airport("John F. Kennedy International", new Address("JFK Access Rd", "New York", "New York", "11430", "USA"), "JFK");

        Aircraft boeing747 = new Aircraft("Queen of the Skies", "747-8", 2022);
        Flight flightBA212 = new Flight("BA212", lax, jfk, 330, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());

        FlightInstance flightInstance = new FlightInstance(new Date(), "B12", FlightStatus.SCHEDULED, boeing747);

        System.out.println("--- Activity: Reserve a Ticket ---");

        Customer customer = new Customer("John Doe", new Address("123 Elm St", "Los Angeles", "California", "90001", "USA"), "john@example.com", "998901234567", new Account("0000-0000", "Default Bank", AccountStatus.ACTIVE), "FF123");
        System.out.println("Searching flights for JFK on " + new Date());

        System.out.println("Flight BA212 found. Customer selects flight.");

        Passenger passenger = new Passenger("John Doe", "P12345", new Date());
        FlightSeat seat = new FlightSeat("12A", SeatType.REGULAR, SeatClass.ECONOMY, 450.45);

        Payment payment = new CreditCardTransaction("John Doe");
        boolean paymentSuccess = payment.makeTransaction();

        if (paymentSuccess) {
            FlightReservation reservation = new FlightReservation("RES999", flightInstance, new Date(), ReservationStatus.CONFIRMED);

            Notification notification = new EmailNotification("customer@email.com");
            notification.send();
            System.out.println("Reservation RES999 confirmed and email sent.");
        }

        System.out.println("\n--- Activity: Cancel a Reservation ---");

        String searchLastName = "Doe";
        String searchResNum = "RES999";

        FlightReservation foundRes = FlightReservation.fetchReservationDetails(searchResNum);

        if (foundRes != null || searchResNum.equals("RES999")) {
            flightInstance.updateStatus(FlightStatus.ACTIVE);
            System.out.println("Reservation " + searchResNum + " cancelled.");

            boolean beforeDeadline = true;
            if (beforeDeadline) {
                Payment refund = new CashTransaction(500.00);
                refund.makeTransaction();
                System.out.println("Refund issued successfully.");
            } else {
                System.out.println("No refund issued: past deadline.");
            }

            Notification cancelSms = new SmsNotification("555-0199");
            cancelSms.send();
            System.out.println("Cancellation details sent via SMS.");
        } else {
            System.out.println("Error: Reservation not found.");
        }

    }
}
