package _26318.q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try {
            System.out.print("Enter Entity ID (>0): ");
            int id = Integer.parseInt(s.nextLine());

            System.out.print("Enter Created Date: ");
            String createdDate = s.nextLine();

            System.out.print("Enter Updated Date: ");
            String updatedDate = s.nextLine();

            System.out.print("Enter Company Name: ");
            String companyName = s.nextLine();

            System.out.print("Enter Company Address: ");
            String companyAddress = s.nextLine();

            System.out.print("Enter Company Phone (10 digits): ");
            String companyPhone = s.nextLine();

            System.out.print("Enter Company Email: ");
            String companyEmail = s.nextLine();

            System.out.print("Enter Department Name: ");
            String departmentName = s.nextLine();

            System.out.print("Enter Department Code: ");
            String departmentCode = s.nextLine();

            System.out.print("Enter Manager Name: ");
            String managerName = s.nextLine();

            System.out.print("Enter Manager Email: ");
            String managerEmail = s.nextLine();

            System.out.print("Enter Manager Phone (10 digits): ");
            String managerPhone = s.nextLine();

            System.out.print("Enter Employee Name: ");
            String employeeName = s.nextLine();

            System.out.print("Enter Employee ID (>0): ");
            int employeeId = Integer.parseInt(s.nextLine());

            System.out.print("Enter Employee Designation: ");
            String designation = s.nextLine();

            System.out.print("Enter Employee Contact (10 digits): ");
            String employeeContact = s.nextLine();

            System.out.print("Enter Total Working Days (>=0): ");
            int totalDays = Integer.parseInt(s.nextLine());

            System.out.print("Enter Present Days (>=0, <= total): ");
            int presentDays = Integer.parseInt(s.nextLine());

            System.out.print("Enter Leave Days (>=0): ");
            int leaveDays = Integer.parseInt(s.nextLine());

            System.out.print("Enter Housing Allowance (>=0): ");
            double housingAllowance = Double.parseDouble(s.nextLine());

            System.out.print("Enter Transport Allowance (>=0): ");
            double transportAllowance = Double.parseDouble(s.nextLine());

            System.out.print("Enter Tax Deduction (>=0): ");
            double taxDeduction = Double.parseDouble(s.nextLine());

            System.out.print("Enter Loan Deduction (>=0): ");
            double loanDeduction = Double.parseDouble(s.nextLine());

            System.out.print("Enter Basic Salary (>0): ");
            double basicSalary = Double.parseDouble(s.nextLine());

            PayrollRecord record = new PayrollRecord(
                    id, createdDate, updatedDate,
                    companyName, companyAddress, companyPhone, companyEmail,
                    departmentName, departmentCode,
                    managerName, managerEmail, managerPhone,
                    employeeName, employeeId, designation, employeeContact,
                    totalDays, presentDays, leaveDays,
                    housingAllowance, transportAllowance,
                    taxDeduction, loanDeduction,
                    basicSalary
            );

            record.calculateNetSalary();

            System.out.println("\n--- Payroll Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Company Name: " + record.getCompanyName());
            System.out.println("Company Address: " + record.getAddress());
            System.out.println("Company Phone: " + record.getPhoneNumber());
            System.out.println("Company Email: " + record.getEmail());
            System.out.println("Department Name: " + record.getDepartmentName());
            System.out.println("Department Code: " + record.getDepartmentCode());
            System.out.println("Manager Name: " + record.getManagerName());
            System.out.println("Manager Email: " + record.getManagerEmail());
            System.out.println("Manager Phone: " + record.getPhone());
            System.out.println("Employee Name: " + record.getEmployeeName());
            System.out.println("Employee ID: " + record.getEmployeeId());
            System.out.println("Designation: " + record.getDesignation());
            System.out.println("Employee Contact: " + record.getContactNumber());
            System.out.println("Total Days: " + record.getTotalDays());
            System.out.println("Present Days: " + record.getPresentDays());
            System.out.println("Leave Days: " + record.getLeaveDays());
            System.out.println("Housing Allowance: " + record.getHousingAllowance());
            System.out.println("Transport Allowance: " + record.getTransportAllowance());
            System.out.println("Tax Deduction: " + record.getTaxDeduction());
            System.out.println("Loan Deduction: " + record.getLoanDeduction());
            System.out.println("Basic Salary: " + record.getBasicSalary());
            System.out.println("Gross Salary: " + record.getGrossSalary());
            System.out.println("Net Salary: " + record.getNetSalary() + " 26318");

        } catch (PayrollDataException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
