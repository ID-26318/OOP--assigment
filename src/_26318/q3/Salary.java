package _26318.q3;

public class Salary extends Deduction {
    private double basicSalary;
    private double grossSalary;
    private double netSalary;

    public Salary(String companyId, String companyName, String companyPhone,
                  String companyEmail, String departmentCode, String departmentName,
                  String managerName,
                  int employeeId, String employeeName, String contactNumber,
                  int totalDays, int presentDays,
                  double allowanceAmount, double deductionAmount,
                  double basicSalary) {
        super(companyId, companyName, companyPhone, companyEmail,
                departmentCode, departmentName, managerName,
                employeeId, employeeName, contactNumber,
                totalDays, presentDays, allowanceAmount, deductionAmount);
        setBasicSalary(basicSalary);

    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        if (basicSalary <= 0) {
            throw new PayrollDataException("Basic salary must be greater than 0");
        }
        this.basicSalary = basicSalary;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(double grossSalary) {
        if (grossSalary <= 0) {
            throw new PayrollDataException("Gross salary must be greater than 0");
        }
        this.grossSalary = grossSalary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        if (netSalary <= 0) {
            throw new PayrollDataException("Net salary must be greater than 0");
        }
        this.netSalary = netSalary;
    }
}
