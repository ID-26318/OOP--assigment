package _26318.q8;

public class Section extends Library {
    private String sectionName;
    private String sectionCode;

    public Section(int id, String createdDate, String updatedDate,
                   String libraryName, String location, String phoneNumber,
                   String sectionName, String sectionCode) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber);
        setSectionName(sectionName);
        setSectionCode(sectionCode);
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        if (sectionName == null || sectionName.trim().isEmpty()) {
            throw new LibraryException("Section name cannot be empty");
        }
        this.sectionName = sectionName;
    }

    public String getSectionCode() {
        return sectionCode;
    }

    public void setSectionCode(String sectionCode) {
        if (sectionCode == null || sectionCode.trim().length() < 3) {
            throw new LibraryException("Section code must have at least 3 characters");
        }
        this.sectionCode = sectionCode;
    }
}
