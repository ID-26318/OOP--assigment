package _26318.q4;

public class RoomType extends Hotel {
    private String roomTypeName;
    private int maxGuests;

    public RoomType(String hotelId, String name, String phone, String email,
                    String roomTypeName, int maxGuests) {
        super(hotelId, name, phone, email);
        setRoomTypeName(roomTypeName);
        setMaxGuests(maxGuests);
    }

    public String getRoomTypeName() {
        return roomTypeName;
    }

    public void setRoomTypeName(String roomTypeName) {
        if (roomTypeName == null || roomTypeName.trim().isEmpty()) {
            throw new HotelReservationException("Room type name cannot be empty");
        }
        this.roomTypeName = roomTypeName;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public void setMaxGuests(int maxGuests) {
        if (maxGuests <= 0) {
            throw new HotelReservationException("Max guests must be greater than 0");
        }
        this.maxGuests = maxGuests;
    }
}
