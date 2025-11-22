package _26318.q3;

public class Entity {
    private String id;

    public Entity(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new PayrollDataException("Entity ID cannot be empty");
        }
        this.id = id;
    }
}
