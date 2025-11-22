package _26318.q2;

public class School extends Entity {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;

    public School(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email)
            throws SchoolDataException {
        super(id, createdDate, updatedDate);
        if (schoolName == null || schoolName.trim().isEmpty()) throw new SchoolDataException("invalid schoolName");
        if (address == null || address.trim().isEmpty()) throw new SchoolDataException("invalid address");
        if (phoneNumber == null || phoneNumber.length() != 10) throw new SchoolDataException("invalid phone");
        if (email == null || !email.contains("@")) throw new SchoolDataException("invalid email");

        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getSchoolName() { return schoolName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}
