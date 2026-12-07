
package model;

public class User {

    protected String username;
    protected String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public String getRole() {
        return "User";
    }

    public void openDashboard() {
        // Overridden by Student and Admin classes
    }
}
