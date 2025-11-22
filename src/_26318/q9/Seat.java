package _26318.q9;

public class Seat extends Passenger {
    private String seatNumber;
    private String seatType;

    public Seat(int id, String createdDate, String updatedDate,
                String airlineName, String address, String contactEmail,
                String flightNumber, String destination, String departureTime,
                String passengerName, String passportNumber, String nationality,
                String seatNumber, String seatType) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                flightNumber, destination, departureTime,
                passengerName, passportNumber, nationality);
        setSeatNumber(seatNumber);
        setSeatType(seatType);
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            throw new AirlineException("Seat number cannot be empty");
        }
        this.seatNumber = seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String seatType) {
        if (seatType == null || seatType.trim().isEmpty()) {
            throw new AirlineException("Seat type cannot be empty");
        }
        if (!seatType.equals("Economy") && !seatType.equals("Business")) {
            throw new AirlineException("Seat type must be Economy or Business");
        }
        this.seatType = seatType;
    }
}
