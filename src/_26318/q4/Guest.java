package _26318.q4;

public class Guest extends Room {
    private String guestName;
    private String guestPhone;

    public Guest(String hotelId, String name, String phone, String email,
                 String roomTypeName, int maxGuests,
                 String roomNumber, double pricePerNight,
                 String guestName, String guestPhone) {
        super(hotelId, name, phone, email, roomTypeName, maxGuests, roomNumber, pricePerNight);
        setGuestName(guestName);
        setGuestPhone(guestPhone);
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        if (guestName == null || guestName.trim().isEmpty()) {
            throw new HotelReservationException("Guest name cannot be empty");
        }
        this.guestName = guestName;
    }

    public String getGuestPhone() {
        return guestPhone;
    }

    public void setGuestPhone(String guestPhone) {
        if (guestPhone == null || !guestPhone.matches("\\d{10}")) {
            throw new HotelReservationException("Guest phone must be 10 digits");
        }
        this.guestPhone = guestPhone;
    }
}
