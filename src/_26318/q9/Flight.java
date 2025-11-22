package _26318.q9;

public class Flight extends Airline {
    private String flightNumber;
    private String destination;
    private String departureTime;

    public Flight(int id, String createdDate, String updatedDate,
                  String airlineName, String address, String contactEmail,
                  String flightNumber, String destination, String departureTime) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail);
        setFlightNumber(flightNumber);
        setDestination(destination);
        setDepartureTime(departureTime);
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new AirlineException("Flight number cannot be empty");
        }
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new AirlineException("Destination cannot be empty");
        }
        this.destination = destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        if (departureTime == null || departureTime.trim().isEmpty()) {
            throw new AirlineException("Departure time cannot be empty");
        }
        this.departureTime = departureTime;
    }
}
