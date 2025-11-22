package _26318.q6;

public class Bank extends Entity {
    private String bankName;
    private String branchCode;
    private String address;

    public Bank(int id, String createdDate, String updatedDate,
                String bankName, String branchCode, String address) {
        super(id, createdDate, updatedDate);
        setBankName(bankName);
        setBranchCode(branchCode);
        setAddress(address);
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        if (bankName == null || bankName.trim().isEmpty()) {
            throw new BankingException("Bank name cannot be empty");
        }
        this.bankName = bankName;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        if (branchCode == null || branchCode.trim().length() < 3) {
            throw new BankingException("Branch code must have at least 3 characters");
        }
        this.branchCode = branchCode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new BankingException("Address cannot be empty");
        }
        this.address = address;
    }
}
