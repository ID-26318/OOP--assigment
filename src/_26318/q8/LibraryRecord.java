package _26318.q8;

public final class LibraryRecord extends Record {

    public LibraryRecord(int id, String createdDate, String updatedDate,
                         String libraryName, String location, String phoneNumber,
                         String sectionName, String sectionCode,
                         String title, String author, String ISBN,
                         String memberName, int memberId, String contactNumber,
                         String borrowDate, String returnDate,
                         double fineAmount, int daysLate,
                         String paymentDate, String paymentMode) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber,
                sectionName, sectionCode,
                title, author, ISBN,
                memberName, memberId, contactNumber,
                borrowDate, returnDate,
                fineAmount, daysLate,
                paymentDate, paymentMode,
                1.0);
    }

    public void calculateFine() {
        double total = getFineAmount() * getDaysLate();
        if (total <= 0) {
            throw new LibraryException("Calculated total fine must be greater than 0");
        }
        setTotalFine(total);
    }
}
