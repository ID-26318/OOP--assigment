package _26318.q2;

public final class StudentRecord extends Fee {

    public StudentRecord(int id, String createdDate, String updatedDate,
                         String schoolName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String teacherName, String subject, String teacherEmail, String phone,
                         String studentName, int rollNumber, String grade, String contactNumber,
                         String courseName, String courseCode, int creditHours,
                         String examName, double maxMarks, String examDate,
                         double obtainedMarks, String remarks,
                         double tuitionFee, double examFee) {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode,
                teacherName, subject, teacherEmail, phone,
                studentName, rollNumber, grade, contactNumber,
                courseName, courseCode, creditHours,
                examName, maxMarks, examDate,
                obtainedMarks, remarks, 1.0,
                tuitionFee, examFee, 1.0);
    }

    public void calculateAverageMarks() {
        if (getMaxMarks() <= 0) {
            throw new SchoolDataException("Max marks must be greater than 0 for average calculation");
        }
        double avg = (getObtainedMarks() / getMaxMarks()) * 100.0;
        if (avg <= 0) {
            throw new SchoolDataException("Average marks must be greater than 0");
        }
        setAverageMarks(avg);
    }

    public void calculateTotalFee() {
        double total = getTuitionFee() + getExamFee();
        if (total <= 0) {
            throw new SchoolDataException("Total fee must be greater than 0");
        }
        setTotalFee(total);
    }
}
