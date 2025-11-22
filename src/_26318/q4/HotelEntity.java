package _26318.q4;

public class HotelEntity {
    private String id;

    public HotelEntity(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new HotelReservationException("ID cannot be empty");
        }
        this.id = id;
    }
}
