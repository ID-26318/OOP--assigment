package _26318.q9;

public class Airline extends Entity {
    private String airlineName;
    private String address;
    private String contactEmail;

    public Airline(int id, String createdDate, String updatedDate,
                   String airlineName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        setAirlineName(airlineName);
        setAddress(address);
        setContactEmail(contactEmail);
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        if (airlineName == null || airlineName.trim().isEmpty()) {
            throw new AirlineException("Airline name cannot be empty");
        }
        this.airlineName = airlineName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new AirlineException("Address cannot be empty");
        }
        this.address = address;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new AirlineException("Invalid email format");
        }
        this.contactEmail = contactEmail;
    }
}
