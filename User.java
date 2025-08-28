public class User {
    private String username;
    private String password;
    private String role; 

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role.toUpperCase();
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return "Username: " + username + " | Role: " + role;
    }

    public String toFileString() {
        return username + "|" + password + "|" + role;
    }

    public static User fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 3) return null;
        return new User(parts[0], parts[1], parts[2]);
    }
}
