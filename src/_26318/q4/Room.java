package _26318.q4;

public class Room extends RoomType {
    private String roomNumber;
    private double pricePerNight;

    public Room(String hotelId, String name, String phone, String email,
                String roomTypeName, int maxGuests,
                String roomNumber, double pricePerNight) {
        super(hotelId, name, phone, email, roomTypeName, maxGuests);
        setRoomNumber(roomNumber);
        setPricePerNight(pricePerNight);
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new HotelReservationException("Room number cannot be empty");
        }
        this.roomNumber = roomNumber;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new HotelReservationException("Price per night must be greater than 0");
        }
        this.pricePerNight = pricePerNight;
    }
}
