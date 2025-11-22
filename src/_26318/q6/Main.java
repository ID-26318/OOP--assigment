package _26318.q6;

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

            System.out.print("Enter Bank Name: ");
            String bankName = s.nextLine();

            System.out.print("Enter Branch Code (>=3 chars): ");
            String branchCode = s.nextLine();

            System.out.print("Enter Bank Address: ");
            String bankAddress = s.nextLine();

            System.out.print("Enter Account Number: ");
            String accountNumber = s.nextLine();

            System.out.print("Enter Account Type: ");
            String accountType = s.nextLine();

            System.out.print("Enter Balance (>=0): ");
            double balance = Double.parseDouble(s.nextLine());

            System.out.print("Enter Customer Name: ");
            String customerName = s.nextLine();

            System.out.print("Enter Customer Email: ");
            String email = s.nextLine();

            System.out.print("Enter Customer Phone (10 digits): ");
            String phone = s.nextLine();

            System.out.print("Enter Transaction ID: ");
            String transactionId = s.nextLine();

            System.out.print("Enter Transaction Type: ");
            String transactionType = s.nextLine();

            System.out.print("Enter Transaction Amount (>0): ");
            double amount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Deposit Amount (>0): ");
            double depositAmount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Deposit Date: ");
            String depositDate = s.nextLine();

            System.out.print("Enter Withdrawal Amount (>0): ");
            double withdrawalAmount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Withdrawal Date: ");
            String withdrawalDate = s.nextLine();

            System.out.print("Enter Loan Amount (>0): ");
            double loanAmount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Interest Rate (>0): ");
            double interestRate = Double.parseDouble(s.nextLine());

            System.out.print("Enter Loan Duration (>0): ");
            double duration = Double.parseDouble(s.nextLine());

            System.out.print("Enter Payment Amount (>0): ");
            double paymentAmount = Double.parseDouble(s.nextLine());

            System.out.print("Enter Payment Date: ");
            String paymentDate = s.nextLine();

            AccountRecord record = new AccountRecord(
                    id, createdDate, updatedDate,
                    bankName, branchCode, bankAddress,
                    accountNumber, accountType, balance,
                    customerName, email, phone,
                    transactionId, transactionType, amount,
                    depositAmount, depositDate,
                    withdrawalAmount, withdrawalDate,
                    loanAmount, interestRate, duration,
                    paymentAmount, paymentDate
            );

            record.calculateInterest();

            System.out.println("\n--- Banking Account Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Bank Name: " + record.getBankName());
            System.out.println("Branch Code: " + record.getBranchCode());
            System.out.println("Bank Address: " + record.getAddress());
            System.out.println("Account Number: " + record.getAccountNumber());
            System.out.println("Account Type: " + record.getAccountType());
            System.out.println("Balance: " + record.getBalance());
            System.out.println("Customer Name: " + record.getCustomerName());
            System.out.println("Customer Email: " + record.getEmail());
            System.out.println("Customer Phone: " + record.getPhoneNumber());
            System.out.println("Transaction ID: " + record.getTransactionId());
            System.out.println("Transaction Type: " + record.getTransactionType());
            System.out.println("Transaction Amount: " + record.getAmount());
            System.out.println("Deposit Amount: " + record.getDepositAmount());
            System.out.println("Deposit Date: " + record.getDepositDate());
            System.out.println("Withdrawal Amount: " + record.getWithdrawalAmount());
            System.out.println("Withdrawal Date: " + record.getWithdrawalDate());
            System.out.println("Loan Amount: " + record.getLoanAmount());
            System.out.println("Interest Rate: " + record.getInterestRate());
            System.out.println("Duration: " + record.getDuration());
            System.out.println("Payment Amount: " + record.getPaymentAmount());
            System.out.println("Payment Date: " + record.getPaymentDate());
            System.out.println("Calculated Interest: " + record.getInterestAmount() + " 26318");

        } catch (BankingException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
