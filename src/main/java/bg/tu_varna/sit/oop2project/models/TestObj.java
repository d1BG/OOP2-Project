package bg.tu_varna.sit.oop2project.models;

public class TestObj {
    private Long id;
    private String name;

    public TestObj(String name) {
        setName(name);
    }

    public TestObj(Long id, String name) {
        setId(id);
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Моля, въведете име.");
        }
        this.name = name.trim();
    }
}