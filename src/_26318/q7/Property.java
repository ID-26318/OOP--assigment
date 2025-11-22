package _26318.q7;

public class Property extends Agent {
    private String propertyCode;
    private String propertyType;
    private double price;

    public Property(int id, String createdDate, String updatedDate,
                    String agencyName, String location, String phoneNumber,
                    String agentName, String email, String licenseNumber,
                    String propertyCode, String propertyType, double price) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                agentName, email, licenseNumber);
        setPropertyCode(propertyCode);
        setPropertyType(propertyType);
        setPrice(price);
    }

    public String getPropertyCode() {
        return propertyCode;
    }

    public void setPropertyCode(String propertyCode) {
        if (propertyCode == null || propertyCode.trim().isEmpty()) {
            throw new RealEstateException("Property code cannot be empty");
        }
        this.propertyCode = propertyCode;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        if (propertyType == null || propertyType.trim().isEmpty()) {
            throw new RealEstateException("Property type cannot be empty");
        }
        this.propertyType = propertyType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new RealEstateException("Price must be greater than 0");
        }
        this.price = price;
    }
}
