package bg.tu_varna.sit.oop2project.models;

public enum Roles {
    ADMIN(3L),
    EMPLOYEE(2L),
    USER(1L);

    private Long id;
    Roles(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

