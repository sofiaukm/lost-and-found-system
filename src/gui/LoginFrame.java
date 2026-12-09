package gui;
 
import javax.swing.*;
import java.awt.*;
import model.User;
import manager.UserManager;
 
public class LoginFrame {
    private JFrame frame;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
 
    public LoginFrame() {
        frame = UIStyle.createFrame("Login", 420, 560);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(UIStyle.BACKGROUND);
        top.setBorder(BorderFactory.createEmptyBorder(60, 0, 28, 0));
        JLabel lblLogo = UIStyle.createLogo(UIStyle.PRIMARY);
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel lblTagline = UIStyle.createMutedLabel("Campus Lost & Found System  ");
        lblTagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        top.add(lblLogo);
        top.add(Box.createVerticalStrut(6));
        top.add(lblTagline);
        frame.add(top, BorderLayout.NORTH);
 
        RoundedPanel card = UIStyle.createCard(new GridLayout(4, 1, 0, 6));
        txtUsername = UIStyle.createTextField();
        txtPassword = UIStyle.createPasswordField();
        card.add(UIStyle.createLabel("Username:"));
        card.add(txtUsername);
        card.add(UIStyle.createLabel("Password:"));
        card.add(txtPassword);
 
        JButton btnLogin = UIStyle.createButton("Login", UIStyle.PRIMARY);
        JPanel content = UIStyle.createContentPanel(new BorderLayout(0, 18));
        content.setBorder(BorderFactory.createEmptyBorder(0, 32, 40, 32));
        content.add(card, BorderLayout.NORTH);
        content.add(btnLogin, BorderLayout.CENTER);
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(UIStyle.BACKGROUND);
        center.add(content, BorderLayout.NORTH);
        frame.add(center, BorderLayout.CENTER);
 
        btnLogin.addActionListener(e -> doLogin());
        frame.getRootPane().setDefaultButton(btnLogin);
        frame.setVisible(true);
    }
 
    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        User user = UserManager.login(username, password);
 
        if (user == null) {
            JOptionPane.showMessageDialog(frame, "Invalid username or password.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            return;
        }
 
        frame.dispose();
        user.openDashboard();
    }
}
