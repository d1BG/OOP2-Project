package bg.tu_varna.sit.oop2project.models;

public class User {
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private Roles roleId;
    private String username;
    private String password;
    private Long officeId;

    public User(String  firstName, String lastName, String phone, String username, String password) {
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.firstName = firstName;
        this.lastName = lastName;
        this.roleId = Roles.USER;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Long getRoleId() {
        return roleId.getId();
    }

    public String getPhone() {
        return phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOfficeId() {
        return officeId;
    }
}
