package _26318.q9;

public final class TicketRecord extends Invoice {

    public TicketRecord(int id, String createdDate, String updatedDate,
                        String airlineName, String address, String contactEmail,
                        String flightNumber, String destination, String departureTime,
                        String passengerName, String passportNumber, String nationality,
                        String seatNumber, String seatType,
                        String ticketNumber, double price,
                        double baggageWeight, double baggageFee,
                        String paymentDate, String paymentMode) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                flightNumber, destination, departureTime,
                passengerName, passportNumber, nationality,
                seatNumber, seatType,
                ticketNumber, price,
                baggageWeight, baggageFee,
                paymentDate, paymentMode,
                1.0);
    }

    public void generateInvoice() {
        double total = getPrice() + getBaggageFee();
        if (total <= 0) {
            throw new AirlineException("Total fare must be greater than 0");
        }
        setTotalFare(total);
    }
}
