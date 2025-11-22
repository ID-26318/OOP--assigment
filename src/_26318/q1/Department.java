package _26318.q1;

public class Department extends Hospital {
    private String departmentName;
    private String departmentCode;

    public Department(int id, String createdDate, String updatedDate,
                      String hospitalName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
        if (departmentName == null || departmentName.trim().isEmpty())
            throw new HospitalDataException("departmentName cannot be null/empty");
        if (departmentCode == null || departmentCode.trim().length() < 3)
            throw new HospitalDataException("departmentCode must be alphanumeric and >= 3 chars");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentCode() { return departmentCode; }
}
