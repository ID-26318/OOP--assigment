package _26318.q7;

public class Agent extends Agency {
    private String agentName;
    private String email;
    private String licenseNumber;

    public Agent(int id, String createdDate, String updatedDate,
                 String agencyName, String location, String phoneNumber,
                 String agentName, String email, String licenseNumber) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber);
        setAgentName(agentName);
        setEmail(email);
        setLicenseNumber(licenseNumber);
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        if (agentName == null || agentName.trim().isEmpty()) {
            throw new RealEstateException("Agent name cannot be empty");
        }
        this.agentName = agentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new RealEstateException("Invalid email format");
        }
        this.email = email;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new RealEstateException("License number cannot be empty");
        }
        this.licenseNumber = licenseNumber;
    }
}
