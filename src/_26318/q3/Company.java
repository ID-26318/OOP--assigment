package _26318.q3;

public class Company extends Entity {
    private String name;
    private String phoneNumber;
    private String email;

    public Company(String id, String name, String phoneNumber, String email) {
        super(id);
        setName(name);
        setPhoneNumber(phoneNumber);
        setEmail(email);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new PayrollDataException("Company name cannot be empty");
        }
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // phone must be exactly 10 digits
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new PayrollDataException("Company phone number must be exactly 10 digits");
        }
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    // simple email validation
    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new PayrollDataException("Invalid company email address");
        }
        this.email = email;
    }
}
