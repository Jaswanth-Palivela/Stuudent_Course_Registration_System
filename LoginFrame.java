import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private JTextField studentIdField;
    private JPasswordField passwordField;
    private JRadioButton adminRadio;
    private JRadioButton studentRadio;

    public LoginFrame() {

        setTitle("Course Registration System - Login");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main background panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 245, 249));
        mainPanel.setLayout(new GridBagLayout());

        // Card panel
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(320, 300));
        card.setBackground(Color.WHITE);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("LOGIN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        // User ID
        gbc.gridy++;
        gbc.gridwidth = 1;
        JLabel idLabel = new JLabel("User ID");
        idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        card.add(idLabel, gbc);

        gbc.gridx = 1;
        studentIdField = new JTextField();
        studentIdField.setPreferredSize(new Dimension(150, 30));
        card.add(studentIdField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        card.add(passLabel, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(150, 30));
        card.add(passwordField, gbc);

        // Radio buttons
        gbc.gridx = 0;
        gbc.gridy++;
        adminRadio = new JRadioButton("Admin");
        adminRadio.setBackground(Color.WHITE);

        gbc.gridx = 1;
        studentRadio = new JRadioButton("Student");
        studentRadio.setBackground(Color.WHITE);

        ButtonGroup group = new ButtonGroup();
        group.add(adminRadio);
        group.add(studentRadio);

        JPanel radioPanel = new JPanel();
        radioPanel.setBackground(Color.WHITE);
        radioPanel.add(adminRadio);
        radioPanel.add(studentRadio);

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        card.add(radioPanel, gbc);

        // Login Button
        gbc.gridy++;
        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(52, 152, 219));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setPreferredSize(new Dimension(200, 35));

        loginBtn.addActionListener(e -> login());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(loginBtn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);
    }

    private void login() {

        String userId = studentIdField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (userId.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter User ID and Password");
            return;
        }

        if (!adminRadio.isSelected() && !studentRadio.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select Admin or Student");
            return;
        }

        try {

            Connection conn = DBConnection.getConnection();

            if (adminRadio.isSelected()) {

                String query = "SELECT * FROM admin WHERE username=? AND password=?";
                PreparedStatement ps = conn.prepareStatement(query);

                ps.setString(1, userId);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    JOptionPane.showMessageDialog(this, "Admin Login Successful");

                    new AdminFrame().setVisible(true);
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin credentials");
                }

            } else if (studentRadio.isSelected()) {

                String query = "SELECT * FROM students WHERE roll_no=? AND password=?";
                PreparedStatement ps = conn.prepareStatement(query);

                ps.setString(1, userId);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    JOptionPane.showMessageDialog(this, "Student Login Successful");

                    new StudentDashboard(userId).setVisible(true);
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Student credentials");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Connection Error");
        }
    }

    public static void main(String[] args) {
        new LoginFrame().setVisible(true);
    }
}