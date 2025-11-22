package _26318.q4;

public class Payment extends StayDetails {
    private double advancePayment;

    public Payment(String hotelId, String name, String phone, String email,
                   String roomTypeName, int maxGuests,
                   String roomNumber, double pricePerNight,
                   String guestName, String guestPhone,
                   int numberOfNights, int numberOfGuests,
                   double advancePayment) {
        super(hotelId, name, phone, email, roomTypeName, maxGuests,
                roomNumber, pricePerNight, guestName, guestPhone,
                numberOfNights, numberOfGuests);
        setAdvancePayment(advancePayment);
    }

    public double getAdvancePayment() {
        return advancePayment;
    }

    public void setAdvancePayment(double advancePayment) {
        if (advancePayment < 0) {
            throw new HotelReservationException("Advance payment cannot be negative");
        }
        this.advancePayment = advancePayment;
    }
}
