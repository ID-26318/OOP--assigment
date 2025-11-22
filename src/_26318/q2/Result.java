package _26318.q2;

public class Result extends Exam {
    private double obtainedMarks;
    private String remarks;
    private double averageMarks;

    public Result(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String phone,
                  String studentName, int rollNumber, String grade, String contactNumber,
                  String courseName, String courseCode, int creditHours,
                  String examName, double maxMarks, String examDate,
                  double obtainedMarks, String remarks, double averageMarks) {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode,
                teacherName, subject, teacherEmail, phone,
                studentName, rollNumber, grade, contactNumber,
                courseName, courseCode, creditHours,
                examName, maxMarks, examDate);
        setObtainedMarks(obtainedMarks);
        setRemarks(remarks);
        setAverageMarks(averageMarks);
    }

    public double getObtainedMarks() {
        return obtainedMarks;
    }

    public void setObtainedMarks(double obtainedMarks) {
        if (obtainedMarks < 0) {
            throw new SchoolDataException("Obtained marks must be >= 0");
        }
        this.obtainedMarks = obtainedMarks;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        if (remarks == null || remarks.trim().isEmpty()) {
            throw new SchoolDataException("Remarks cannot be empty");
        }
        this.remarks = remarks;
    }

    public double getAverageMarks() {
        return averageMarks;
    }

    public void setAverageMarks(double averageMarks) {
        if (averageMarks <= 0) {
            throw new SchoolDataException("Average marks must be greater than 0");
        }
        this.averageMarks = averageMarks;
    }
}
