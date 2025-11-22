package _26318.q3;

public class Manager extends Department {
    private String managerName;

    public Manager(String companyId, String companyName, String companyPhone,
                   String companyEmail, String departmentCode, String departmentName,
                   String managerName) {
        super(companyId, companyName, companyPhone, companyEmail, departmentCode, departmentName);
        setManagerName(managerName);
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        if (managerName == null || managerName.trim().isEmpty()) {
            throw new PayrollDataException("Manager name cannot be empty");
        }
        this.managerName = managerName;
    }
}
