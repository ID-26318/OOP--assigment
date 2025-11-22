package _26318.q5;

public final class RentalRecord extends Invoice {

    public RentalRecord(int id, String createdDate, String updatedDate,
                        String companyName, String address, String phoneNumber,
                        String branchName, String locationCode,
                        String vehicleType, String registrationNumber, double dailyRate,
                        String customerName, String licenseNumber, String contactNumber,
                        String rentalDate, String returnDate, int rentalDays,
                        double rentalCharge, double penaltyCharge,
                        String paymentMode, String transactionId) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                branchName, locationCode, vehicleType, registrationNumber, dailyRate,
                customerName, licenseNumber, contactNumber,
                rentalDate, returnDate, rentalDays,
                rentalCharge, penaltyCharge,
                paymentMode, transactionId,
                1.0);
    }

    public void calculateTotalCharge() {
        double total = getRentalCharge() + getPenaltyCharge();
        if (total <= 0) {
            throw new VehicleRentalException("Total charge must be greater than 0");
        }
        setTotalCharge(total);
    }
}
