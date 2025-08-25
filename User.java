public class User {
    private String name;
    private String role;

    public User(String name, String role) {
        this.name = name;
        this.role = role.toUpperCase();
    }

    public String getName() { return name; }
    public String getRole() { return role; }
    public void setName(String name) { this.name = name; }
    public void setRole(String role) { this.role = role.toUpperCase(); }

    @Override
    public String toString() {
        return "User Name: " + name + "\nRole: " + role;
    }
}
