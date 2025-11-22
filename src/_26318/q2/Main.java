package _26318.q2;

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

            System.out.print("Enter School Name: ");
            String schoolName = s.nextLine();

            System.out.print("Enter School Address: ");
            String schoolAddress = s.nextLine();

            System.out.print("Enter School Phone (10 digits): ");
            String schoolPhone = s.nextLine();

            System.out.print("Enter School Email: ");
            String schoolEmail = s.nextLine();

            System.out.print("Enter Department Name: ");
            String departmentName = s.nextLine();

            System.out.print("Enter Department Code: ");
            String departmentCode = s.nextLine();

            System.out.print("Enter Teacher Name: ");
            String teacherName = s.nextLine();

            System.out.print("Enter Teacher Subject: ");
            String subject = s.nextLine();

            System.out.print("Enter Teacher Email: ");
            String teacherEmail = s.nextLine();

            System.out.print("Enter Teacher Phone (10 digits): ");
            String teacherPhone = s.nextLine();

            System.out.print("Enter Student Name: ");
            String studentName = s.nextLine();

            System.out.print("Enter Student Roll Number (>0): ");
            int rollNumber = Integer.parseInt(s.nextLine());

            System.out.print("Enter Student Grade: ");
            String grade = s.nextLine();

            System.out.print("Enter Student Contact Number: ");
            String contactNumber = s.nextLine();

            System.out.print("Enter Course Name: ");
            String courseName = s.nextLine();

            System.out.print("Enter Course Code: ");
            String courseCode = s.nextLine();

            System.out.print("Enter Credit Hours (>0): ");
            int creditHours = Integer.parseInt(s.nextLine());

            System.out.print("Enter Exam Name: ");
            String examName = s.nextLine();

            System.out.print("Enter Max Marks (>0): ");
            double maxMarks = Double.parseDouble(s.nextLine());

            System.out.print("Enter Exam Date: ");
            String examDate = s.nextLine();

            System.out.print("Enter Obtained Marks (>=0): ");
            double obtainedMarks = Double.parseDouble(s.nextLine());

            System.out.print("Enter Result Remarks: ");
            String remarks = s.nextLine();

            System.out.print("Enter Tuition Fee (>0): ");
            double tuitionFee = Double.parseDouble(s.nextLine());

            System.out.print("Enter Exam Fee (>0): ");
            double examFee = Double.parseDouble(s.nextLine());

            StudentRecord record = new StudentRecord(
                    id, createdDate, updatedDate,
                    schoolName, schoolAddress, schoolPhone, schoolEmail,
                    departmentName, departmentCode,
                    teacherName, subject, teacherEmail, teacherPhone,
                    studentName, rollNumber, grade, contactNumber,
                    courseName, courseCode, creditHours,
                    examName, maxMarks, examDate,
                    obtainedMarks, remarks,
                    tuitionFee, examFee
            );

            record.calculateAverageMarks();
            record.calculateTotalFee();

            System.out.println("\n--- Student Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("School Name: " + record.getSchoolName());
            System.out.println("School Address: " + record.getAddress());
            System.out.println("School Phone: " + record.getPhoneNumber());
            System.out.println("School Email: " + record.getEmail());
            System.out.println("Department Name: " + record.getDepartmentName());
            System.out.println("Department Code: " + record.getDepartmentCode());
            System.out.println("Teacher Name: " + record.getTeacherName());
            System.out.println("Subject: " + record.getSubject());
            System.out.println("Teacher Email: " + record.getTeacherEmail());
            System.out.println("Teacher Phone: " + record.getPhone());
            System.out.println("Student Name: " + record.getStudentName());
            System.out.println("Roll Number: " + record.getRollNumber());
            System.out.println("Grade: " + record.getGrade());
            System.out.println("Student Contact: " + record.getContactNumber());
            System.out.println("Course Name: " + record.getCourseName());
            System.out.println("Course Code: " + record.getCourseCode());
            System.out.println("Credit Hours: " + record.getCreditHours());
            System.out.println("Exam Name: " + record.getExamName());
            System.out.println("Max Marks: " + record.getMaxMarks());
            System.out.println("Exam Date: " + record.getExamDate());
            System.out.println("Obtained Marks: " + record.getObtainedMarks());
            System.out.println("Remarks: " + record.getRemarks());
            System.out.println("Average Marks: " + record.getAverageMarks());
            System.out.println("Tuition Fee: " + record.getTuitionFee());
            System.out.println("Exam Fee: " + record.getExamFee());
            System.out.println("Total Fee: " + record.getTotalFee() + " 26318");

        } catch (SchoolDataException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
