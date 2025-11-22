package _26318.q5;

public class Branch extends Company {
    private String branchName;
    private String locationCode;

    public Branch(int id, String createdDate, String updatedDate,
                  String companyName, String address, String phoneNumber,
                  String branchName, String locationCode) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber);
        setBranchName(branchName);
        setLocationCode(locationCode);
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        if (branchName == null || branchName.trim().isEmpty()) {
            throw new VehicleRentalException("Branch name cannot be empty");
        }
        this.branchName = branchName;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public void setLocationCode(String locationCode) {
        if (locationCode == null || !locationCode.matches("[a-zA-Z0-9]{3,}")) {
            throw new VehicleRentalException("Location code must be alphanumeric and at least 3 characters");
        }
        this.locationCode = locationCode;
    }
}
