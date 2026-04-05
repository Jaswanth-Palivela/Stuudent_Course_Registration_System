import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class StudentLoginFrame extends JFrame implements ActionListener {

    JTextField rollField;
    JPasswordField passField;
    JButton loginBtn;

    public StudentLoginFrame() {

        setTitle("Student Login");
        setSize(450,300);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 245, 249));

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(300, 200));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Student Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16)); // keeping default feel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // Roll No
        gbc.gridy++;
        card.add(new JLabel("Roll No"), gbc);
        gbc.gridx = 1;
        rollField = new JTextField();
        card.add(rollField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Password"), gbc);
        gbc.gridx = 1;
        passField = new JPasswordField();
        card.add(passField, gbc);

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(52, 152, 219));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);

        loginBtn.addActionListener(this);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(loginBtn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String roll = rollField.getText();
        String pass = new String(passField.getPassword());

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM students WHERE roll_no=? AND password=?");

            ps.setString(1, roll);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                new StudentDashboard(roll);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}