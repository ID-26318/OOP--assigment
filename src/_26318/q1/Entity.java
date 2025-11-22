package _26318.q1;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws HospitalDataException {
        if (id <= 0) throw new HospitalDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty())
            throw new HospitalDataException("createdDate cannot be null/empty");
        if (updatedDate == null || updatedDate.trim().isEmpty())
            throw new HospitalDataException("updatedDate cannot be null/empty");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }

    public void setCreatedDate(String createdDate) throws HospitalDataException {
        if (createdDate == null || createdDate.trim().isEmpty()) throw new HospitalDataException("createdDate cannot be null/empty");
        this.createdDate = createdDate;
    }
    public void setUpdatedDate(String updatedDate) throws HospitalDataException {
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new HospitalDataException("updatedDate cannot be null/empty");
        this.updatedDate = updatedDate;
    }
}
