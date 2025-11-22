package _26318.q10;

public class Store extends Entity {
    private String storeName;
    private String address;
    private String email;

    public Store(int id, String createdDate, String updatedDate,
                 String storeName, String address, String email) {
        super(id, createdDate, updatedDate);
        setStoreName(storeName);
        setAddress(address);
        setEmail(email);
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        if (storeName == null || storeName.trim().isEmpty()) {
            throw new ShoppingException("Store name cannot be empty");
        }
        this.storeName = storeName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new ShoppingException("Address cannot be empty");
        }
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new ShoppingException("Invalid email format");
        }
        this.email = email;
    }
}
