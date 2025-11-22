package _26318.q2;

public class Fee extends Result {
    private double tuitionFee;
    private double examFee;
    private double totalFee;

    public Fee(int id, String createdDate, String updatedDate,
               String schoolName, String address, String phoneNumber, String email,
               String departmentName, String departmentCode,
               String teacherName, String subject, String teacherEmail, String phone,
               String studentName, int rollNumber, String grade, String contactNumber,
               String courseName, String courseCode, int creditHours,
               String examName, double maxMarks, String examDate,
               double obtainedMarks, String remarks, double averageMarks,
               double tuitionFee, double examFee, double totalFee) {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode,
                teacherName, subject, teacherEmail, phone,
                studentName, rollNumber, grade, contactNumber,
                courseName, courseCode, creditHours,
                examName, maxMarks, examDate,
                obtainedMarks, remarks, averageMarks);
        setTuitionFee(tuitionFee);
        setExamFee(examFee);
        setTotalFee(totalFee);
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        if (tuitionFee <= 0) {
            throw new SchoolDataException("Tuition fee must be greater than 0");
        }
        this.tuitionFee = tuitionFee;
    }

    public double getExamFee() {
        return examFee;
    }

    public void setExamFee(double examFee) {
        if (examFee <= 0) {
            throw new SchoolDataException("Exam fee must be greater than 0");
        }
        this.examFee = examFee;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        if (totalFee <= 0) {
            throw new SchoolDataException("Total fee must be greater than 0");
        }
        this.totalFee = totalFee;
    }
}
