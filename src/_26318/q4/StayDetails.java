package _26318.q4;

public class StayDetails extends Guest {
    private int numberOfNights;
    private int numberOfGuests;

    public StayDetails(String hotelId, String name, String phone, String email,
                       String roomTypeName, int maxGuests,
                       String roomNumber, double pricePerNight,
                       String guestName, String guestPhone,
                       int numberOfNights, int numberOfGuests) {
        super(hotelId, name, phone, email, roomTypeName, maxGuests,
                roomNumber, pricePerNight, guestName, guestPhone);
        setNumberOfNights(numberOfNights);
        setNumberOfGuests(numberOfGuests);
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        if (numberOfNights <= 0) {
            throw new HotelReservationException("Number of nights must be greater than 0");
        }
        this.numberOfNights = numberOfNights;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        if (numberOfGuests <= 0) {
            throw new HotelReservationException("Number of guests must be greater than 0");
        }
        if (numberOfGuests > getMaxGuests()) {
            throw new HotelReservationException("Number of guests cannot exceed max guests");
        }
        this.numberOfGuests = numberOfGuests;
    }
}
