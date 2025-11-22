package _26318.q5;

public class Rental extends Customer {
    private String rentalDate;
    private String returnDate;
    private int rentalDays;

    public Rental(int id, String createdDate, String updatedDate,
                  String companyName, String address, String phoneNumber,
                  String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  String rentalDate, String returnDate, int rentalDays) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                branchName, locationCode, vehicleType, registrationNumber, dailyRate,
                customerName, licenseNumber, contactNumber);
        setRentalDate(rentalDate);
        setReturnDate(returnDate);
        setRentalDays(rentalDays);
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        if (rentalDate == null || rentalDate.trim().isEmpty()) {
            throw new VehicleRentalException("Rental date cannot be empty");
        }
        this.rentalDate = rentalDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        if (returnDate == null || returnDate.trim().isEmpty()) {
            throw new VehicleRentalException("Return date cannot be empty");
        }
        this.returnDate = returnDate;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays <= 0) {
            throw new VehicleRentalException("Rental days must be greater than 0");
        }
        this.rentalDays = rentalDays;
    }
}
