package ecosteps;
package ecosteps;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPanel extends JPanel {
    private Main mainFrame;
    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginPanel(Main mainFrame) {
        this.mainFrame = mainFrame;
        initializeComponents();
    }

    private void initializeComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Title
        JLabel titleLabel = new JLabel("Login");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 30, 0);
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 10, 5, 10);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Serif", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        add(emailLabel, gbc);

        emailField = new JTextField(15);
        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST;
        add(emailField, gbc);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Serif", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST;
        add(passwordField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loginButton = new JButton("Login");
        JButton goToSignUpButton = new JButton("Go to Sign Up");

        loginButton.addActionListener(e -> handleLogin());
        goToSignUpButton.addActionListener(e -> mainFrame.showPanel("Signup"));

        buttonPanel.add(loginButton);
        buttonPanel.add(goToSignUpButton);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 0, 0);
        add(buttonPanel, gbc);
    }

    private void handleLogin() {
        String email = emailField.getText();
        char[] passwordChars = passwordField.getPassword();
        String password = new String(passwordChars);

        try (Connection c = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/ecosteps",
                "postgres",
                "croissant");
             PreparedStatement pstmt = c.prepareStatement(
                     "SELECT \"Name\", \"Password\" FROM users WHERE \"Email\" = ?")) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("Password");
                String userName = rs.getString("Name");

                if (password.equals(storedPassword)) {
                    JOptionPane.showMessageDialog(this, "Login successful!");
                    mainFrame.setCurrentUser(userName);
                    mainFrame.showPanel("Dashboard");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Incorrect password.",
                            "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Email not found. Go back to Sign Up",
                        "Login Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void clearFields() {
        emailField.setText("");
        passwordField.setText("");
    }
}