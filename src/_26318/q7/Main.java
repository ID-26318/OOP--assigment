package _26318.q7;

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

            System.out.print("Enter Agency Name: ");
            String agencyName = s.nextLine();

            System.out.print("Enter Agency Location: ");
            String location = s.nextLine();

            System.out.print("Enter Agency Phone (10 digits): ");
            String phoneNumber = s.nextLine();

            System.out.print("Enter Agent Name: ");
            String agentName = s.nextLine();

            System.out.print("Enter Agent Email: ");
            String agentEmail = s.nextLine();

            System.out.print("Enter Agent License Number: ");
            String licenseNumber = s.nextLine();

            System.out.print("Enter Property Code: ");
            String propertyCode = s.nextLine();

            System.out.print("Enter Property Type: ");
            String propertyType = s.nextLine();

            System.out.print("Enter Property Price (>0): ");
            double price = Double.parseDouble(s.nextLine());

            System.out.print("Enter Seller Name: ");
            String sellerName = s.nextLine();

            System.out.print("Enter Seller Contact Number: ");
            String sellerContact = s.nextLine();

            System.out.print("Enter Buyer Name: ");
            String buyerName = s.nextLine();

            System.out.print("Enter Buyer Email: ");
            String buyerEmail = s.nextLine();

            System.out.print("Enter Agreement Date: ");
            String agreementDate = s.nextLine();

            System.out.print("Enter Agreement Terms: ");
            String terms = s.nextLine();

            System.out.print("Enter Payment Amount (>0): ");
            double paymentAmount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Payment Date: ");
            String paymentDate = s.nextLine();

            System.out.print("Enter Commission Rate (>=0): ");
            double commissionRate = Double.parseDouble(s.nextLine());

            RealEstateRecord record = new RealEstateRecord(
                    id, createdDate, updatedDate,
                    agencyName, location, phoneNumber,
                    agentName, agentEmail, licenseNumber,
                    propertyCode, propertyType, price,
                    sellerName, sellerContact,
                    buyerName, buyerEmail,
                    agreementDate, terms,
                    paymentAmount, paymentDate,
                    commissionRate
            );

            record.calculateCommission();

            System.out.println("\n--- Real Estate Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Agency Name: " + record.getAgencyName());
            System.out.println("Agency Location: " + record.getLocation());
            System.out.println("Agency Phone: " + record.getPhoneNumber());
            System.out.println("Agent Name: " + record.getAgentName());
            System.out.println("Agent Email: " + record.getEmail());
            System.out.println("Agent License: " + record.getLicenseNumber());
            System.out.println("Property Code: " + record.getPropertyCode());
            System.out.println("Property Type: " + record.getPropertyType());
            System.out.println("Property Price: " + record.getPrice());
            System.out.println("Seller Name: " + record.getSellerName());
            System.out.println("Seller Contact: " + record.getContactNumber());
            System.out.println("Buyer Name: " + record.getBuyerName());
            System.out.println("Buyer Email: " + record.getEmail());
            System.out.println("Agreement Date: " + record.getAgreementDate());
            System.out.println("Agreement Terms: " + record.getTerms());
            System.out.println("Payment Amount: " + record.getPaymentAmount());
            System.out.println("Payment Date: " + record.getPaymentDate());
            System.out.println("Commission Rate: " + record.getCommissionRate());
            System.out.println("Commission Amount: " + record.getCommissionAmount() + " 26318");

        } catch (RealEstateException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
