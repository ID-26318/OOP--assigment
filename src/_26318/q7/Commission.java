package _26318.q7;

public class Commission extends Payment {
    private double commissionRate;
    private double commissionAmount;

    public Commission(int id, String createdDate, String updatedDate,
                      String agencyName, String location, String phoneNumber,
                      String agentName, String agentEmail, String licenseNumber,
                      String propertyCode, String propertyType, double price,
                      String sellerName, String sellerContactNumber,
                      String buyerName, String buyerEmail,
                      String agreementDate, String terms,
                      double paymentAmount, String paymentDate,
                      double commissionRate, double commissionAmount) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                agentName, agentEmail, licenseNumber,
                propertyCode, propertyType, price,
                sellerName, sellerContactNumber,
                buyerName, buyerEmail,
                agreementDate, terms,
                paymentAmount, paymentDate);
        setCommissionRate(commissionRate);
        setCommissionAmount(commissionAmount);
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        if (commissionRate < 0) {
            throw new RealEstateException("Commission rate cannot be negative");
        }
        this.commissionRate = commissionRate;
    }

    public double getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(double commissionAmount) {
        if (commissionAmount < 0) {
            throw new RealEstateException("Commission amount cannot be negative");
        }
        this.commissionAmount = commissionAmount;
    }
}
