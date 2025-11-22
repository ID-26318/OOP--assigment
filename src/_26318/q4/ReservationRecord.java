package _26318.q4;

public final class ReservationRecord extends Bill {

    public ReservationRecord(String hotelId, String name, String phone, String email,
                             String roomTypeName, int maxGuests,
                             String roomNumber, double pricePerNight,
                             String guestName, String guestPhone,
                             int numberOfNights, int numberOfGuests,
                             double advancePayment) {
        super(hotelId, name, phone, email, roomTypeName, maxGuests,
                roomNumber, pricePerNight, guestName, guestPhone,
                numberOfNights, numberOfGuests, advancePayment);
    }

    public void calculateBill() {
        double total = getPricePerNight() * getNumberOfNights();
        setTotalAmount(total);
        double remaining = total - getAdvancePayment();
        setRemainingAmount(remaining);
    }
}
