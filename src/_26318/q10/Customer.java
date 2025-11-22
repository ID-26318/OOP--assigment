package _26318.q10;

public class Customer extends Product {
    private String customerName;
    private String contactNumber;
    private String customerAddress;

    public Customer(int id, String createdDate, String updatedDate,
                    String storeName, String address, String email,
                    String categoryName, String categoryCode,
                    String productName, String productCode, double price,
                    String customerName, String contactNumber, String customerAddress) {
        super(id, createdDate, updatedDate, storeName, address, email,
                categoryName, categoryCode,
                productName, productCode, price);
        setCustomerName(customerName);
        setContactNumber(contactNumber);
        setCustomerAddress(customerAddress);
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new ShoppingException("Customer name cannot be empty");
        }
        this.customerName = customerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new ShoppingException("Contact number cannot be empty");
        }
        this.contactNumber = contactNumber;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        if (customerAddress == null || customerAddress.trim().isEmpty()) {
            throw new ShoppingException("Customer address cannot be empty");
        }
        this.customerAddress = customerAddress;
    }
}
