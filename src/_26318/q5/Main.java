package _26318.q5;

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

            System.out.print("Enter Branch Name: ");
            String branchName = s.nextLine();

            System.out.print("Enter Branch Location Code (>=3, alphanumeric): ");
            String locationCode = s.nextLine();

            System.out.print("Enter Vehicle Type: ");
            String vehicleType = s.nextLine();

            System.out.print("Enter Registration Number: ");
            String registrationNumber = s.nextLine();

            System.out.print("Enter Daily Rate (>0): ");
            double dailyRate = Double.parseDouble(s.nextLine());

            System.out.print("Enter Customer Name: ");
            String customerName = s.nextLine();

            System.out.print("Enter License Number: ");
            String licenseNumber = s.nextLine();

            System.out.print("Enter Customer Contact Number (10 digits): ");
            String contactNumber = s.nextLine();

            System.out.print("Enter Rental Date: ");
            String rentalDate = s.nextLine();

            System.out.print("Enter Return Date: ");
            String returnDate = s.nextLine();

            System.out.print("Enter Rental Days (>0): ");
            int rentalDays = Integer.parseInt(s.nextLine());

            System.out.print("Enter Rental Charge (>=0): ");
            double rentalCharge = Double.parseDouble(s.nextLine());

            System.out.print("Enter Penalty Charge (>=0): ");
            double penaltyCharge = Double.parseDouble(s.nextLine());

            System.out.print("Enter Payment Mode: ");
            String paymentMode = s.nextLine();

            System.out.print("Enter Transaction ID: ");
            String transactionId = s.nextLine();

            RentalRecord record = new RentalRecord(
                    id, createdDate, updatedDate,
                    companyName, companyAddress, companyPhone,
                    branchName, locationCode,
                    vehicleType, registrationNumber, dailyRate,
                    customerName, licenseNumber, contactNumber,
                    rentalDate, returnDate, rentalDays,
                    rentalCharge, penaltyCharge,
                    paymentMode, transactionId
            );

            record.calculateTotalCharge();

            System.out.println("\n--- Vehicle Rental Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Company: " + record.getCompanyName());
            System.out.println("Company Address: " + record.getAddress());
            System.out.println("Company Phone: " + record.getPhoneNumber());
            System.out.println("Branch: " + record.getBranchName());
            System.out.println("Location Code: " + record.getLocationCode());
            System.out.println("Vehicle Type: " + record.getVehicleType());
            System.out.println("Registration Number: " + record.getRegistrationNumber());
            System.out.println("Daily Rate: " + record.getDailyRate());
            System.out.println("Customer Name: " + record.getCustomerName());
            System.out.println("License Number: " + record.getLicenseNumber());
            System.out.println("Customer Contact: " + record.getContactNumber());
            System.out.println("Rental Date: " + record.getRentalDate());
            System.out.println("Return Date: " + record.getReturnDate());
            System.out.println("Rental Days: " + record.getRentalDays());
            System.out.println("Rental Charge: " + record.getRentalCharge());
            System.out.println("Penalty Charge: " + record.getPenaltyCharge());
            System.out.println("Payment Mode: " + record.getPaymentMode());
            System.out.println("Transaction ID: " + record.getTransactionId());
            System.out.println("Total Charge: " + record.getTotalCharge() + " 26318");

        } catch (VehicleRentalException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
