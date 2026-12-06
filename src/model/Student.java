
package model;

import gui.StudentDashboard;

public class Student extends User {

    private String matricNo;

    public Student(String username, String password, String matricNo) {
        super(username, password);
        this.matricNo = matricNo;
    }

    public String getMatricNo() {
        return matricNo;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public void openDashboard() {
        StudentDashboard dashboard = new StudentDashboard();
        dashboard.setVisible(true);
    }
}
