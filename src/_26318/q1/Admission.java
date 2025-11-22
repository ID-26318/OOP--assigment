package _26318.q1;

public class Admission extends Patient {
    private String admissionDate;
    private String roomNumber;
    private double roomCharges;

    public Admission(int id, String createdDate, String updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String phone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     String admissionDate, String roomNumber, double roomCharges) {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode,
                doctorName, specialization, doctorEmail, phone,
                nurseName, shift, yearsOfExperience,
                patientName, age, gender, contactNumber);
        setAdmissionDate(admissionDate);
        setRoomNumber(roomNumber);
        setRoomCharges(roomCharges);
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        if (admissionDate == null || admissionDate.trim().isEmpty()) {
            throw new HospitalDataException("Admission date cannot be empty");
        }
        this.admissionDate = admissionDate;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new HospitalDataException("Room number cannot be empty");
        }
        this.roomNumber = roomNumber;
    }

    public double getRoomCharges() {
        return roomCharges;
    }

    public void setRoomCharges(double roomCharges) {
        if (roomCharges <= 0) {
            throw new HospitalDataException("Room charges must be greater than 0");
        }
        this.roomCharges = roomCharges;
    }
}
