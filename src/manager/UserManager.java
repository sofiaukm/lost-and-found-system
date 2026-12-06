
package manager;

import java.util.ArrayList;

import model.User;
import model.Student;
import model.Admin;

public class UserManager {

    private static ArrayList<User> users = new ArrayList<>();
    private static User currentUser;

    public static void loadSampleUsers() {

        users.clear();

        users.add(new Student("student1", "12345", "A123456"));
        users.add(new Student("student2", "12345", "A654321"));
        users.add(new Admin("admin", "admin123"));
    }

    public static User login(String username, String password) {

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.checkPassword(password)) {

                currentUser = user;
                return currentUser;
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
