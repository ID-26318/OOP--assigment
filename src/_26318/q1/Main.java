package _26318.q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {

            System.out.print("Enter Entity ID (number): ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Created Date (e.g., 2025-01-01): ");
            String createdDate = sc.nextLine();
            System.out.print("Enter Updated Date: ");
            String updatedDate = sc.nextLine();


            System.out.print("Hospital Name: ");
            String hospitalName = sc.nextLine();
            System.out.print("Hospital Address: ");
            String hospitalAddress = sc.nextLine();
            System.out.print("Hospital Phone (10 digits): ");
            String hospitalPhone = sc.nextLine();
            System.out.print("Hospital Email: ");
            String hospitalEmail = sc.nextLine();


            System.out.print("Department Name: ");
            String departmentName = sc.nextLine();
            System.out.print("Department Code (>=3 chars): ");
            String departmentCode = sc.nextLine();


            System.out.print("Doctor Name: ");
            String doctorName = sc.nextLine();
            System.out.print("Doctor Specialization: ");
            String specialization = sc.nextLine();
            System.out.print("Doctor Email: ");
            String doctorEmail = sc.nextLine();
            System.out.print("Doctor Phone (10 digits): ");
            String doctorPhone = sc.nextLine();


            System.out.print("Nurse Name: ");
            String nurseName = sc.nextLine();
            System.out.print("Nurse Shift (Day/Night): ");
            String shift = sc.nextLine();
            System.out.print("Nurse Years of Experience (int): ");
            int years = sc.nextInt(); sc.nextLine();


            System.out.print("Patient Name: ");
            String patientName = sc.nextLine();
            System.out.print("Patient Age (int): ");
            int age = sc.nextInt(); sc.nextLine();
            System.out.print("Patient Gender (Male/Female/Other): ");
            String gender = sc.nextLine();
            System.out.print("Patient Contact (10 digits): ");
            String patientContact = sc.nextLine();


            System.out.print("Admission Date: ");
            String admissionDate = sc.nextLine();
            System.out.print("Room Number: ");
            String roomNumber = sc.nextLine();
            System.out.print("Room Charges (double): ");
            double roomCharges = sc.nextDouble(); sc.nextLine();


            System.out.print("Diagnosis: ");
            String diagnosis = sc.nextLine();
            System.out.print("Treatment Given: ");
            String treatmentGiven = sc.nextLine();
            System.out.print("Treatment Cost (double): ");
            double treatmentCost = sc.nextDouble(); sc.nextLine();

            // Bill details
            System.out.print("Doctor Fee (double): ");
            double doctorFee = sc.nextDouble(); sc.nextLine();
            System.out.print("Medicine Cost (double): ");
            double medicineCost = sc.nextDouble(); sc.nextLine();

            HospitalRecord record = new HospitalRecord(
                    id, createdDate, updatedDate,
                    hospitalName, hospitalAddress, hospitalPhone, hospitalEmail,
                    departmentName, departmentCode,
                    doctorName, specialization, doctorEmail, doctorPhone,
                    nurseName, shift, years,
                    patientName, age, gender, patientContact,
                    admissionDate, roomNumber, roomCharges,
                    diagnosis, treatmentGiven, treatmentCost,
                    doctorFee, medicineCost
            );

            System.out.println();
            record.displayRecordWithID();

        } catch (HospitalDataException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
