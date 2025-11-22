package _26318.q3;

public class Department extends Company {
    private String departmentCode;
    private String departmentName;

    public Department(String companyId, String companyName, String companyPhone,
                      String companyEmail, String departmentCode, String departmentName) {
        super(companyId, companyName, companyPhone, companyEmail);
        setDepartmentCode(departmentCode);
        setDepartmentName(departmentName);
    }

    public String getDepartmentCode() {
        return departmentCode;
    }


    public void setDepartmentCode(String departmentCode) {
        if (departmentCode == null || !departmentCode.matches("[a-zA-Z0-9]{3,}")) {
            throw new PayrollDataException("Department code must be alphanumeric and at least 3 characters");
        }
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new PayrollDataException("Department name cannot be empty");
        }
        this.departmentName = departmentName;
    }
}
