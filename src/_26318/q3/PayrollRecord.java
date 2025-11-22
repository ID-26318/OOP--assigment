package _26318.q3;

import java.util.Scanner;

public final class PayrollRecord extends Salary {

    public PayrollRecord(String companyId, String companyName, String companyPhone,
                         String companyEmail, String departmentCode, String departmentName,
                         String managerName,
                         int employeeId, String employeeName, String contactNumber,
                         int totalDays, int presentDays,
                         double allowanceAmount, double deductionAmount,
                         double basicSalary) {
        super(companyId, companyName, companyPhone, companyEmail,
                departmentCode, departmentName, managerName,
                employeeId, employeeName, contactNumber,
                totalDays, presentDays, allowanceAmount, deductionAmount,
                basicSalary);
    }


    public void calculateNetSalary() {
        double gross = getBasicSalary() + getAllowanceAmount();
        setGrossSalary(gross);

        double net = gross - getDeductionAmount();
        setNetSalary(net);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter Company ID: ");
            String companyId = scanner.nextLine();

            System.out.print("Enter Company Name: ");
            String companyName = scanner.nextLine();

            System.out.print("Enter Company Phone (10 digits): ");
            String companyPhone = scanner.nextLine();

            System.out.print("Enter Company Email: ");
            String companyEmail = scanner.nextLine();

            System.out.print("Enter Department Code (alphanumeric, >=3): ");
            String departmentCode = scanner.nextLine();

            System.out.print("Enter Department Name: ");
            String departmentName = scanner.nextLine();

            System.out.print("Enter Manager Name: ");
            String managerName = scanner.nextLine();

            System.out.print("Enter Employee ID (>0): ");
            int employeeId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Employee Name: ");
            String employeeName = scanner.nextLine();

            System.out.print("Enter Employee Contact Number (10 digits): ");
            String contactNumber = scanner.nextLine();

            System.out.print("Enter Total Working Days: ");
            int totalDays = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Present Days: ");
            int presentDays = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Allowance Amount (>=0): ");
            double allowanceAmount = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Deduction Amount (>=0): ");
            double deductionAmount = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Basic Salary (>0): ");
            double basicSalary = Double.parseDouble(scanner.nextLine());

            PayrollRecord record = new PayrollRecord(
                    companyId, companyName, companyPhone, companyEmail,
                    departmentCode, departmentName, managerName,
                    employeeId, employeeName, contactNumber,
                    totalDays, presentDays,
                    allowanceAmount, deductionAmount,
                    basicSalary
            );

            record.calculateNetSalary();


            System.out.println("\n--- Payroll Summary 26318 ---");
            System.out.println("Company: " + record.getName());
            System.out.println("Department: " + record.getDepartmentName()
                    + " (" + record.getDepartmentCode() + ")");
            System.out.println("Manager: " + record.getManagerName());
            System.out.println("Employee: " + record.getEmployeeName()
                    + " [ID: " + record.getEmployeeId() + "]");
            System.out.println("Basic Salary: " + record.getBasicSalary());
            System.out.println("Allowance: " + record.getAllowanceAmount());
            System.out.println("Deduction: " + record.getDeductionAmount());
            System.out.println("Gross Salary: " + record.getGrossSalary());
            System.out.println("Net Salary: " + record.getNetSalary() + " 26318");  // <-- IMPORTANT

        } catch (PayrollDataException ex) {
            System.out.println("Validation Error: " + ex.getMessage() + " 26318");
        } catch (NumberFormatException ex) {
            System.out.println("Invalid number format. 26318");
        } finally {
            scanner.close();
        }
    }
}
