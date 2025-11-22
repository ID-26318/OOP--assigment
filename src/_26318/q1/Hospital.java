package _26318.q1;

public class Hospital extends Entity {
    private String hospitalName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hospital(int id, String createdDate, String updatedDate,
                    String hospitalName, String address, String phoneNumber, String email) throws HospitalDataException {
        super(id, createdDate, updatedDate);
        if (hospitalName == null || hospitalName.trim().isEmpty())
            throw new HospitalDataException("hospitalName cannot be null/empty");
        if (address == null || address.trim().isEmpty())
            throw new HospitalDataException("address cannot be null/empty");
        if (phoneNumber == null || phoneNumber.length() != 10)
            throw new HospitalDataException("phone must be 10 digits");
        if (email == null || !email.contains("@"))
            throw new HospitalDataException("invalid email");
        this.hospitalName = hospitalName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getHospitalName() { return hospitalName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }

    public void setHospitalName(String hospitalName) throws HospitalDataException {
        if (hospitalName == null || hospitalName.trim().isEmpty()) throw new HospitalDataException("hospitalName cannot be null/empty");
        this.hospitalName = hospitalName;
    }
}
