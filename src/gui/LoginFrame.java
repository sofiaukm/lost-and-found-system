
package gui;

import javax.swing.*;
import java.awt.*;

import manager.UserManager;
import model.User;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {

        setTitle("Campus Lost & Found - Login");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5, 1, 10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        JLabel lblTitle = new JLabel(
            "Campus Lost & Found",
            SwingConstants.CENTER
        );
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel lblUsername = new JLabel("Username:");
        txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        txtPassword = new JPasswordField();

        btnLogin = new JButton("Login");

        mainPanel.add(lblTitle);
        mainPanel.add(lblUsername);
        mainPanel.add(txtUsername);
        mainPanel.add(lblPassword);
        mainPanel.add(txtPassword);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnLogin);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> login());
        txtPassword.addActionListener(e -> login());
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter your username and password.",
                "Login Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        User user = UserManager.login(username, password);

        if (user != null) {

            JOptionPane.showMessageDialog(
                this,
                "Login successful! Welcome " + user.getUsername()
            );

            user.openDashboard();
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
