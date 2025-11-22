package _26318.q2;

public class Student extends Teacher {
    private String studentName;
    private int rollNumber;
    private String grade;
    private String contactNumber;

    public Student(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone,
                   String studentName, int rollNumber, String grade, String contactNumber)
            throws SchoolDataException {

        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, phone);

        if (studentName == null || studentName.trim().isEmpty()) throw new SchoolDataException("invalid studentName");
        if (rollNumber <= 0) throw new SchoolDataException("invalid roll");
        if (grade == null || grade.trim().isEmpty()) throw new SchoolDataException("invalid grade");
        if (contactNumber == null || contactNumber.length() != 10) throw new SchoolDataException("invalid contact");

        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.contactNumber = contactNumber;
    }

    public String getStudentName() { return studentName; }
    public int getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public String getContactNumber() { return contactNumber; }
}
