package _26318.q8;

public class Member extends Book {
    private String memberName;
    private int memberId;
    private String contactNumber;

    public Member(int id, String createdDate, String updatedDate,
                  String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber,
                sectionName, sectionCode,
                title, author, ISBN);
        setMemberName(memberName);
        setMemberId(memberId);
        setContactNumber(contactNumber);
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        if (memberName == null || memberName.trim().isEmpty()) {
            throw new LibraryException("Member name cannot be empty");
        }
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        if (memberId <= 0) {
            throw new LibraryException("Member ID must be greater than 0");
        }
        this.memberId = memberId;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new LibraryException("Contact number cannot be empty");
        }
        this.contactNumber = contactNumber;
    }
}
