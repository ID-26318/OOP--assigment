package _26318.q2;

public class Department extends School {
    private String departmentName;
    private String departmentCode;

    public Department(int id, String createdDate, String updatedDate,
                      String schoolName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email);

        if (departmentName == null || departmentName.trim().isEmpty())
            throw new SchoolDataException("invalid departmentName");
        if (departmentCode == null || departmentCode.trim().length() < 3)
            throw new SchoolDataException("invalid departmentCode");

        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentCode() { return departmentCode; }
}
