package _26318.q3;

public class Employee extends Manager {
    private int employeeId;
    private String employeeName;
    private String contactNumber;

    public Employee(String companyId, String companyName, String companyPhone,
                    String companyEmail, String departmentCode, String departmentName,
                    String managerName,
                    int employeeId, String employeeName, String contactNumber) {
        super(companyId, companyName, companyPhone, companyEmail, departmentCode, departmentName, managerName);
        setEmployeeId(employeeId);
        setEmployeeName(employeeName);
        setContactNumber(contactNumber);
    }

    public int getEmployeeId() {
        return employeeId;
    }


    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            throw new PayrollDataException("Employee ID must be greater than 0");
        }
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        if (employeeName == null || employeeName.trim().isEmpty()) {
            throw new PayrollDataException("Employee name cannot be empty");
        }
        this.employeeName = employeeName;
    }

    public String getContactNumber() {
        return contactNumber;
    }


    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !contactNumber.matches("\\d{10}")) {
            throw new PayrollDataException("Employee contact number must be exactly 10 digits");
        }
        this.contactNumber = contactNumber;
    }
}
