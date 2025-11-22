package _26318.q1;

public class Nurse extends Doctor {
    private String nurseName;
    private String shift; // Day or Night
    private int yearsOfExperience;

    public Nurse(int id, String createdDate, String updatedDate,
                 String hospitalName, String address, String phoneNumber, String email,
                 String departmentName, String departmentCode,
                 String doctorName, String specialization, String doctorEmail, String doctorPhone,
                 String nurseName, String shift, int yearsOfExperience) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone);
        if (nurseName == null || nurseName.trim().isEmpty()) throw new HospitalDataException("nurseName cannot be empty");
        if (shift == null || !(shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")))
            throw new HospitalDataException("shift must be 'Day' or 'Night'");
        if (yearsOfExperience < 0) throw new HospitalDataException("yearsOfExperience must be >= 0");
        this.nurseName = nurseName;
        this.shift = shift;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getNurseName() { return nurseName; }
    public String getShift() { return shift; }
    public int getYearsOfExperience() { return yearsOfExperience; }
}
