package model;


public class users {
    public String username;
    public String password;
    public String role;

    public users(String username, String password_hash, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}
