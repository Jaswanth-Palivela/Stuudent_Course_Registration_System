import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class ChangePasswordFrame extends JFrame implements ActionListener {

    JPasswordField oldPass, newPass, confirmPass;
    JButton update;

    String roll;

    public ChangePasswordFrame(String roll) {

        this.roll = roll;

        setTitle("Change Password");
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 245, 249));

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Change Password", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // Old Password
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Old Password"), gbc);

        gbc.gridx = 1;
        oldPass = new JPasswordField(15);
        card.add(oldPass, gbc);

        // New Password
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("New Password"), gbc);

        gbc.gridx = 1;
        newPass = new JPasswordField(15);
        card.add(newPass, gbc);

        // Confirm Password
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Confirm Password"), gbc);

        gbc.gridx = 1;
        confirmPass = new JPasswordField(15);
        card.add(confirmPass, gbc);

        // Button
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        update = new JButton("Update Password");
        update.setBackground(new Color(52, 152, 219));
        update.setForeground(Color.WHITE);
        update.setFocusPainted(false);

        update.addActionListener(this);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(update);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        pack(); // ✅ auto size fix
        setLocationRelativeTo(null); // center again
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement check = con.prepareStatement(
                    "SELECT password FROM students WHERE roll_no=?");

            check.setString(1, roll);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                String dbPass = rs.getString("password");
                String old = new String(oldPass.getPassword());

                if (dbPass.equals(old)) {

                    String newP = new String(newPass.getPassword());
                    String confirmP = new String(confirmPass.getPassword());

                    // Confirm password validation
                    if (!newP.equals(confirmP)) {
                        JOptionPane.showMessageDialog(this, "Passwords do not match");
                        return;
                    }

                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE students SET password=? WHERE roll_no=?");

                    ps.setString(1, newP);
                    ps.setString(2, roll);

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Password Updated");

                } else {
                    JOptionPane.showMessageDialog(this, "Wrong Old Password");
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}