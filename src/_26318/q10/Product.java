package _26318.q10;

public class Product extends Category {
    private String productName;
    private String productCode;
    private double price;

    public Product(int id, String createdDate, String updatedDate,
                   String storeName, String address, String email,
                   String categoryName, String categoryCode,
                   String productName, String productCode, double price) {
        super(id, createdDate, updatedDate, storeName, address, email,
                categoryName, categoryCode);
        setProductName(productName);
        setProductCode(productCode);
        setPrice(price);
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new ShoppingException("Product name cannot be empty");
        }
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        if (productCode == null || productCode.trim().isEmpty()) {
            throw new ShoppingException("Product code cannot be empty");
        }
        this.productCode = productCode;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new ShoppingException("Price must be greater than 0");
        }
        this.price = price;
    }
}
