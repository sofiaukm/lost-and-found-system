package manager;
 
import java.util.ArrayList;
import model.Admin;
import model.Student;
import model.User;
 
public class UserManager {
    private static ArrayList<User> users = new ArrayList<>();
    private static User currentUser;
 
    public static void loadSampleUsers() {
        users.add(new Student("ali", "ali123", "A200001"));
        users.add(new Student("mira", "mira123", "A200002"));
        users.add(new Admin("admin", "admin123"));
    }
 
    public static User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.checkPassword(password)) {
                currentUser = user;
                return user;
            }
        }
        return null;
    }
 
    public static User getCurrentUser() {
        return currentUser;
    }
 
    public static void logout() {
        currentUser = null;
    }
}
