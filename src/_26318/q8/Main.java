package _26318.q8;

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

            System.out.print("Enter Library Name: ");
            String libraryName = s.nextLine();

            System.out.print("Enter Library Location: ");
            String location = s.nextLine();

            System.out.print("Enter Library Phone (10 digits): ");
            String phoneNumber = s.nextLine();

            System.out.print("Enter Section Name: ");
            String sectionName = s.nextLine();

            System.out.print("Enter Section Code (>=3 chars): ");
            String sectionCode = s.nextLine();

            System.out.print("Enter Book Title: ");
            String title = s.nextLine();

            System.out.print("Enter Book Author: ");
            String author = s.nextLine();

            System.out.print("Enter Book ISBN (>=10 chars): ");
            String isbn = s.nextLine();

            System.out.print("Enter Member Name: ");
            String memberName = s.nextLine();

            System.out.print("Enter Member ID (>0): ");
            int memberId = Integer.parseInt(s.nextLine());

            System.out.print("Enter Member Contact Number: ");
            String contactNumber = s.nextLine();

            System.out.print("Enter Borrow Date: ");
            String borrowDate = s.nextLine();

            System.out.print("Enter Return Date: ");
            String returnDate = s.nextLine();

            System.out.print("Enter Fine Amount per Day (>=0): ");
            double fineAmount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Days Late (>=0): ");
            int daysLate = Integer.parseInt(s.nextLine());

            System.out.print("Enter Payment Date: ");
            String paymentDate = s.nextLine();

            System.out.print("Enter Payment Mode: ");
            String paymentMode = s.nextLine();

            LibraryRecord record = new LibraryRecord(
                    id, createdDate, updatedDate,
                    libraryName, location, phoneNumber,
                    sectionName, sectionCode,
                    title, author, isbn,
                    memberName, memberId, contactNumber,
                    borrowDate, returnDate,
                    fineAmount, daysLate,
                    paymentDate, paymentMode
            );

            record.calculateFine();

            System.out.println("\n--- Library Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Library Name: " + record.getLibraryName());
            System.out.println("Library Location: " + record.getLocation());
            System.out.println("Library Phone: " + record.getPhoneNumber());
            System.out.println("Section Name: " + record.getSectionName());
            System.out.println("Section Code: " + record.getSectionCode());
            System.out.println("Book Title: " + record.getTitle());
            System.out.println("Book Author: " + record.getAuthor());
            System.out.println("Book ISBN: " + record.getISBN());
            System.out.println("Member Name: " + record.getMemberName());
            System.out.println("Member ID: " + record.getMemberId());
            System.out.println("Member Contact: " + record.getContactNumber());
            System.out.println("Borrow Date: " + record.getBorrowDate());
            System.out.println("Return Date: " + record.getReturnDate());
            System.out.println("Fine Amount per Day: " + record.getFineAmount());
            System.out.println("Days Late: " + record.getDaysLate());
            System.out.println("Payment Date: " + record.getPaymentDate());
            System.out.println("Payment Mode: " + record.getPaymentMode());
            System.out.println("Total Fine: " + record.getTotalFine() + " 26318");

        } catch (LibraryException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
