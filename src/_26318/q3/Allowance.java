package _26318.q3;

public class Allowance extends Attendance {
    private double allowanceAmount;

    public Allowance(String companyId, String companyName, String companyPhone,
                     String companyEmail, String departmentCode, String departmentName,
                     String managerName,
                     int employeeId, String employeeName, String contactNumber,
                     int totalDays, int presentDays,
                     double allowanceAmount) {
        super(companyId, companyName, companyPhone, companyEmail,
                departmentCode, departmentName, managerName,
                employeeId, employeeName, contactNumber,
                totalDays, presentDays);
        setAllowanceAmount(allowanceAmount);
    }

    public double getAllowanceAmount() {
        return allowanceAmount;
    }

    public void setAllowanceAmount(double allowanceAmount) {
        if (allowanceAmount < 0) {
            throw new PayrollDataException("Allowance cannot be negative");
        }
        this.allowanceAmount = allowanceAmount;
    }
}
