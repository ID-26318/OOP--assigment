package _26318.q7;

public class Agreement extends Buyer {
    private String agreementDate;
    private String terms;

    public Agreement(int id, String createdDate, String updatedDate,
                     String agencyName, String location, String phoneNumber,
                     String agentName, String agentEmail, String licenseNumber,
                     String propertyCode, String propertyType, double price,
                     String sellerName, String sellerContactNumber,
                     String buyerName, String buyerEmail,
                     String agreementDate, String terms) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                agentName, agentEmail, licenseNumber,
                propertyCode, propertyType, price,
                sellerName, sellerContactNumber,
                buyerName, buyerEmail);
        setAgreementDate(agreementDate);
        setTerms(terms);
    }

    public String getAgreementDate() {
        return agreementDate;
    }

    public void setAgreementDate(String agreementDate) {
        if (agreementDate == null || agreementDate.trim().isEmpty()) {
            throw new RealEstateException("Agreement date cannot be empty");
        }
        this.agreementDate = agreementDate;
    }

    public String getTerms() {
        return terms;
    }

    public void setTerms(String terms) {
        if (terms == null || terms.trim().isEmpty()) {
            throw new RealEstateException("Terms cannot be empty");
        }
        this.terms = terms;
    }
}
