package _26318.q4;

public class Hotel extends HotelEntity {
    private String name;
    private String phone;
    private String email;

    public Hotel(String id, String name, String phone, String email) {
        super(id);
        setName(name);
        setPhone(phone);
        setEmail(email);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new HotelReservationException("Hotel name cannot be empty");
        }
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new HotelReservationException("Phone must be 10 digits");
        }
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new HotelReservationException("Invalid email");
        }
        this.email = email;
    }
}
