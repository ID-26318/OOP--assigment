package _26318.q4;

public class Bill extends Payment {
    private double totalAmount;
    private double remainingAmount;

    public Bill(String hotelId, String name, String phone, String email,
                String roomTypeName, int maxGuests,
                String roomNumber, double pricePerNight,
                String guestName, String guestPhone,
                int numberOfNights, int numberOfGuests,
                double advancePayment) {
        super(hotelId, name, phone, email, roomTypeName, maxGuests,
                roomNumber, pricePerNight, guestName, guestPhone,
                numberOfNights, numberOfGuests, advancePayment);
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        if (totalAmount <= 0) {
            throw new HotelReservationException("Total amount must be greater than 0");
        }
        this.totalAmount = totalAmount;
    }

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(double remainingAmount) {
        if (remainingAmount < 0) {
            throw new HotelReservationException("Remaining amount cannot be negative");
        }
        this.remainingAmount = remainingAmount;
    }
}
