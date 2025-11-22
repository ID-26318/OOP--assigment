package _26318.q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try {
            System.out.print("Enter Entity ID (>0): ");
            int id = Integer.parseInt(s.nextLine());

            System.out.print("Enter Created Date: ");
            String createdDate = s.nextLine();

            System.out.print("Enter Updated Date: ");
            String updatedDate = s.nextLine();

            System.out.print("Enter Hospital Name: ");
            String hospitalName = s.nextLine();

            System.out.print("Enter Hospital Address: ");
            String hospitalAddress = s.nextLine();

            System.out.print("Enter Hospital Phone (10 digits): ");
            String hospitalPhone = s.nextLine();

            System.out.print("Enter Hospital Email: ");
            String hospitalEmail = s.nextLine();

            System.out.print("Enter Department Name: ");
            String departmentName = s.nextLine();

            System.out.print("Enter Department Code: ");
            String departmentCode = s.nextLine();

            System.out.print("Enter Doctor Name: ");
            String doctorName = s.nextLine();

            System.out.print("Enter Doctor Specialization: ");
            String specialization = s.nextLine();

            System.out.print("Enter Doctor Email: ");
            String doctorEmail = s.nextLine();

            System.out.print("Enter Doctor Phone (10 digits): ");
            String doctorPhone = s.nextLine();

            System.out.print("Enter Nurse Name: ");
            String nurseName = s.nextLine();

            System.out.print("Enter Nurse Shift (Day/Night): ");
            String shift = s.nextLine();

            System.out.print("Enter Nurse Years of Experience (>=0): ");
            int yearsOfExperience = Integer.parseInt(s.nextLine());

            System.out.print("Enter Patient Name: ");
            String patientName = s.nextLine();

            System.out.print("Enter Patient Age (>0): ");
            int age = Integer.parseInt(s.nextLine());

            System.out.print("Enter Patient Gender (Male/Female/Other): ");
            String gender = s.nextLine();

            System.out.print("Enter Patient Contact Number: ");
            String contactNumber = s.nextLine();

            System.out.print("Enter Admission Date: ");
            String admissionDate = s.nextLine();

            System.out.print("Enter Room Number: ");
            String roomNumber = s.nextLine();

            System.out.print("Enter Room Charges (>0): ");
            double roomCharges = Double.parseDouble(s.nextLine());

            System.out.print("Enter Diagnosis: ");
            String diagnosis = s.nextLine();

            System.out.print("Enter Treatment Given: ");
            String treatmentGiven = s.nextLine();

            System.out.print("Enter Treatment Cost (>0): ");
            double treatmentCost = Double.parseDouble(s.nextLine());

            System.out.print("Enter Doctor Fee (>0): ");
            double doctorFee = Double.parseDouble(s.nextLine());

            System.out.print("Enter Medicine Cost (>0): ");
            double medicineCost = Double.parseDouble(s.nextLine());

            HospitalRecord record = new HospitalRecord(
                    id, createdDate, updatedDate,
                    hospitalName, hospitalAddress, hospitalPhone, hospitalEmail,
                    departmentName, departmentCode,
                    doctorName, specialization, doctorEmail, doctorPhone,
                    nurseName, shift, yearsOfExperience,
                    patientName, age, gender, contactNumber,
                    admissionDate, roomNumber, roomCharges,
                    diagnosis, treatmentGiven, treatmentCost,
                    doctorFee, medicineCost
            );

            record.generateBill();

            System.out.println("\n--- Hospital Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Hospital Name: " + record.getHospitalName());
            System.out.println("Hospital Address: " + record.getAddress());
            System.out.println("Hospital Phone: " + record.getPhoneNumber());
            System.out.println("Hospital Email: " + record.getEmail());
            System.out.println("Department Name: " + record.getDepartmentName());
            System.out.println("Department Code: " + record.getDepartmentCode());
            System.out.println("Doctor Name: " + record.getDoctorName());
            System.out.println("Specialization: " + record.getSpecialization());
            System.out.println("Doctor Email: " + record.getDoctorEmail());
            System.out.println("Doctor Phone: " + record.getPhone());
            System.out.println("Nurse Name: " + record.getNurseName());
            System.out.println("Shift: " + record.getShift());
            System.out.println("Years Of Experience: " + record.getYearsOfExperience());
            System.out.println("Patient Name: " + record.getPatientName());
            System.out.println("Age: " + record.getAge());
            System.out.println("Gender: " + record.getGender());
            System.out.println("Patient Contact: " + record.getContactNumber());
            System.out.println("Admission Date: " + record.getAdmissionDate());
            System.out.println("Room Number: " + record.getRoomNumber());
            System.out.println("Room Charges: " + record.getRoomCharges());
            System.out.println("Diagnosis: " + record.getDiagnosis());
            System.out.println("Treatment Given: " + record.getTreatmentGiven());
            System.out.println("Treatment Cost: " + record.getTreatmentCost());
            System.out.println("Doctor Fee: " + record.getDoctorFee());
            System.out.println("Medicine Cost: " + record.getMedicineCost());
            System.out.println("Total Bill: " + record.getTotalBill() + " 26318");

        } catch (HospitalDataException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
