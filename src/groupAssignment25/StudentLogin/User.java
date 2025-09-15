package groupAssignment25.StudentLogin;

public class User {

    private String username;
    private String password;
    private String role;

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role.toLowerCase();
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public void setPassword(String newPass) {
        this.password = newPass;
    }

    @Override
    public String toString() {
        return "Username: " + username + ", Role: " + role;
    }

}
