package _26318.q10;

public class Category extends Store {
    private String categoryName;
    private String categoryCode;

    public Category(int id, String createdDate, String updatedDate,
                    String storeName, String address, String email,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, storeName, address, email);
        setCategoryName(categoryName);
        setCategoryCode(categoryCode);
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new ShoppingException("Category name cannot be empty");
        }
        this.categoryName = categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        if (categoryCode == null || categoryCode.trim().length() < 3) {
            throw new ShoppingException("Category code must have at least 3 characters");
        }
        this.categoryCode = categoryCode;
    }
}
