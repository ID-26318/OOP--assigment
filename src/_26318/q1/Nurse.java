package _26318.q1;

public class Nurse extends Doctor {
    private String nurseName;
    private String shift;
    private int yearsOfExperience;

    public Nurse(int id, String createdDate, String updatedDate,
                 String hospitalName, String address, String phoneNumber, String email,
                 String departmentName, String departmentCode,
                 String doctorName, String specialization, String doctorEmail, String phone,
                 String nurseName, String shift, int yearsOfExperience) {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode,
                doctorName, specialization, doctorEmail, phone);
        setNurseName(nurseName);
        setShift(shift);
        setYearsOfExperience(yearsOfExperience);
    }

    public String getNurseName() {
        return nurseName;
    }

    public void setNurseName(String nurseName) {
        if (nurseName == null || nurseName.trim().isEmpty()) {
            throw new HospitalDataException("Nurse name cannot be empty");
        }
        this.nurseName = nurseName;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        if (!"Day".equals(shift) && !"Night".equals(shift)) {
            throw new HospitalDataException("Shift must be Day or Night");
        }
        this.shift = shift;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new HospitalDataException("Years of experience must be >= 0");
        }
        this.yearsOfExperience = yearsOfExperience;
    }
}
