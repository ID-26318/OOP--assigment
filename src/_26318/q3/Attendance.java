package _26318.q3;

public class Attendance extends Employee {
    private int totalDays;
    private int presentDays;
    private int leaveDays;

    public Attendance(int id, String createdDate, String updatedDate,
                      String companyName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode,
                      String managerName, String managerEmail, String phone,
                      String employeeName, int employeeId, String designation, String contactNumber,
                      int totalDays, int presentDays, int leaveDays) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
                departmentName, departmentCode,
                managerName, managerEmail, phone,
                employeeName, employeeId, designation, contactNumber);
        setTotalDays(totalDays);
        setPresentDays(presentDays);
        setLeaveDays(leaveDays);
    }

    public int getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(int totalDays) {
        if (totalDays < 0) {
            throw new PayrollDataException("Total days must be >= 0");
        }
        this.totalDays = totalDays;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public void setPresentDays(int presentDays) {
        if (presentDays < 0) {
            throw new PayrollDataException("Present days must be >= 0");
        }
        if (presentDays > totalDays) {
            throw new PayrollDataException("Present days cannot be greater than total days");
        }
        this.presentDays = presentDays;
    }

    public int getLeaveDays() {
        return leaveDays;
    }

    public void setLeaveDays(int leaveDays) {
        if (leaveDays < 0) {
            throw new PayrollDataException("Leave days must be >= 0");
        }
        this.leaveDays = leaveDays;
    }
}
