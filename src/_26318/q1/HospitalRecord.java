package _26318.q1;

public final class HospitalRecord extends Bill {
    public HospitalRecord(int id, String createdDate, String updatedDate,
                          String hospitalName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode,
                          String doctorName, String specialization, String doctorEmail, String doctorPhone,
                          String nurseName, String shift, int yearsOfExperience,
                          String patientName, int age, String gender, String contactNumber,
                          String admissionDate, String roomNumber, double roomCharges,
                          String diagnosis, String treatmentGiven, double treatmentCost,
                          double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medicineCost);
    }

    public void displayRecordWithID() {

        System.out.println("=== HOSPITAL RECORD (Student ID: 26318) ===");
        System.out.println("Entity ID: " + getId());
        System.out.println("Created: " + getCreatedDate() + " | Updated: " + getUpdatedDate());
        System.out.println("Hospital: " + getHospitalName() + " | Address: " + getAddress());
        System.out.println("Hospital Phone: " + getPhoneNumber() + " | Email: " + getEmail());
        System.out.println("Department: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
        System.out.println("Doctor: " + getDoctorName() + " | Specialization: " + getSpecialization());
        System.out.println("Doctor Contact: " + getDoctorPhone() + " | Doctor Email: " + getDoctorEmail());
        System.out.println("Nurse: " + getNurseName() + " | Shift: " + getShift() + " | Years: " + getYearsOfExperience());
        System.out.println("Patient: " + getPatientName() + " | Age: " + getAge() + " | Gender: " + getGender());
        System.out.println("Patient Contact: " + getContactNumber());
        System.out.println("Admission Date: " + getAdmissionDate() + " | Room: " + getRoomNumber() + " | Room Charges: " + getRoomCharges());
        System.out.println("Diagnosis: " + getDiagnosis());
        System.out.println("Treatment Given: " + getTreatmentGiven() + " | Treatment Cost: " + getTreatmentCost());
        System.out.println("Doctor Fee: " + getDoctorFee() + " | Medicine Cost: " + getMedicineCost());
        System.out.println("TOTAL BILL (including StudentID appended): " + getTotalBill() + " - 26318");
    }
}
