package _26318.q3;

public class Attendance extends Employee {
    private int totalDays;
    private int presentDays;

    public Attendance(String companyId, String companyName, String companyPhone,
                      String companyEmail, String departmentCode, String departmentName,
                      String managerName,
                      int employeeId, String employeeName, String contactNumber,
                      int totalDays, int presentDays) {
        super(companyId, companyName, companyPhone, companyEmail,
                departmentCode, departmentName, managerName,
                employeeId, employeeName, contactNumber);
        setTotalDays(totalDays);
        setPresentDays(presentDays);
    }

    public int getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(int totalDays) {
        if (totalDays < 0) {
            throw new PayrollDataException("Total days cannot be negative");
        }
        this.totalDays = totalDays;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public void setPresentDays(int presentDays) {
        if (presentDays < 0) {
            throw new PayrollDataException("Present days cannot be negative");
        }
        if (presentDays > totalDays) {
            throw new PayrollDataException("Present days cannot be greater than total days");
        }
        this.presentDays = presentDays;
    }
}
