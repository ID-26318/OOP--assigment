package _26318.q7;

public class Buyer extends Seller {
    private String buyerName;
    private String email;

    public Buyer(int id, String createdDate, String updatedDate,
                 String agencyName, String location, String phoneNumber,
                 String agentName, String agentEmail, String licenseNumber,
                 String propertyCode, String propertyType, double price,
                 String sellerName, String sellerContactNumber,
                 String buyerName, String email) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                agentName, agentEmail, licenseNumber,
                propertyCode, propertyType, price,
                sellerName, sellerContactNumber);
        setBuyerName(buyerName);
        setEmail(email);
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        if (buyerName == null || buyerName.trim().isEmpty()) {
            throw new RealEstateException("Buyer name cannot be empty");
        }
        this.buyerName = buyerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new RealEstateException("Invalid buyer email format");
        }
        this.email = email;
    }
}
