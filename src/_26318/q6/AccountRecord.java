package _26318.q6;

public final class AccountRecord extends Payment {
    private double interestAmount;

    public AccountRecord(int id, String createdDate, String updatedDate,
                         String bankName, String branchCode, String address,
                         String accountNumber, String accountType, double balance,
                         String customerName, String email, String phoneNumber,
                         String transactionId, String transactionType, double amount,
                         double depositAmount, String depositDate,
                         double withdrawalAmount, String withdrawalDate,
                         double loanAmount, double interestRate, double duration,
                         double paymentAmount, String paymentDate) {
        super(id, createdDate, updatedDate, bankName, branchCode, address,
                accountNumber, accountType, balance,
                customerName, email, phoneNumber,
                transactionId, transactionType, amount,
                depositAmount, depositDate,
                withdrawalAmount, withdrawalDate,
                loanAmount, interestRate, duration,
                paymentAmount, paymentDate);
    }

    public void calculateInterest() {
        double interest = (getLoanAmount() * getInterestRate() * getDuration()) / 100.0;
        if (interest <= 0) {
            throw new BankingException("Calculated interest must be greater than 0");
        }
        this.interestAmount = interest;
    }

    public double getInterestAmount() {
        return interestAmount;
    }
}
