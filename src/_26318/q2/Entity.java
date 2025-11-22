package _26318.q2;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty()) throw new SchoolDataException("invalid createdDate");
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new SchoolDataException("invalid updatedDate");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}
