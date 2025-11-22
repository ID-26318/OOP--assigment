package _26318.q1;

public class Doctor extends Department {
    private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String doctorPhone;

    public Doctor(int id, String createdDate, String updatedDate,
                  String hospitalName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String doctorName, String specialization, String doctorEmail, String doctorPhone) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
        if (doctorName == null || doctorName.trim().isEmpty()) throw new HospitalDataException("doctorName cannot be empty");
        if (specialization == null || specialization.trim().isEmpty()) throw new HospitalDataException("specialization cannot be empty");
        if (doctorEmail == null || !doctorEmail.contains("@")) throw new HospitalDataException("invalid doctor email");
        if (doctorPhone == null || doctorPhone.length() != 10) throw new HospitalDataException("doctor phone must be 10 digits");
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.doctorEmail = doctorEmail;
        this.doctorPhone = doctorPhone;
    }

    public String getDoctorName() { return doctorName; }
    public String getSpecialization() { return specialization; }
    public String getDoctorEmail() { return doctorEmail; }
    public String getDoctorPhone() { return doctorPhone; }
}
