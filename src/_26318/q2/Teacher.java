package _26318.q2;

public class Teacher extends Department {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String phone;

    public Teacher(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone) {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode);
        setTeacherName(teacherName);
        setSubject(subject);
        setTeacherEmail(teacherEmail);
        setPhone(phone);
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        if (teacherName == null || teacherName.trim().isEmpty()) {
            throw new SchoolDataException("Teacher name cannot be empty");
        }
        this.teacherName = teacherName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new SchoolDataException("Subject cannot be empty");
        }
        this.subject = subject;
    }

    public String getTeacherEmail() {
        return teacherEmail;
    }

    public void setTeacherEmail(String teacherEmail) {
        if (teacherEmail == null || !teacherEmail.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new SchoolDataException("Invalid teacher email");
        }
        this.teacherEmail = teacherEmail;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new SchoolDataException("Teacher phone must be 10 digits");
        }
        this.phone = phone;
    }
}
