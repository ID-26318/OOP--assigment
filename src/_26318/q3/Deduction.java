package _26318.q3;

public class Deduction extends Allowance {
    private double deductionAmount;

    public Deduction(String companyId, String companyName, String companyPhone,
                     String companyEmail, String departmentCode, String departmentName,
                     String managerName,
                     int employeeId, String employeeName, String contactNumber,
                     int totalDays, int presentDays,
                     double allowanceAmount, double deductionAmount) {
        super(companyId, companyName, companyPhone, companyEmail,
                departmentCode, departmentName, managerName,
                employeeId, employeeName, contactNumber,
                totalDays, presentDays, allowanceAmount);
        setDeductionAmount(deductionAmount);
    }

    public double getDeductionAmount() {
        return deductionAmount;
    }

    public void setDeductionAmount(double deductionAmount) {
        if (deductionAmount < 0) {
            throw new PayrollDataException("Deduction cannot be negative");
        }
        this.deductionAmount = deductionAmount;
    }
}
