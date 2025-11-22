package _26318.q7;

public class Agency extends Entity {
    private String agencyName;
    private String location;
    private String phoneNumber;

    public Agency(int id, String createdDate, String updatedDate,
                  String agencyName, String location, String phoneNumber) {
        super(id, createdDate, updatedDate);
        setAgencyName(agencyName);
        setLocation(location);
        setPhoneNumber(phoneNumber);
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        if (agencyName == null || agencyName.trim().isEmpty()) {
            throw new RealEstateException("Agency name cannot be empty");
        }
        this.agencyName = agencyName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new RealEstateException("Location cannot be empty");
        }
        this.location = location;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new RealEstateException("Phone number must be 10 digits");
        }
        this.phoneNumber = phoneNumber;
    }
}
