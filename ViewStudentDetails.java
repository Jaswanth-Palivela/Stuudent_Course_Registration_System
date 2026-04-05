import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class ViewStudentDetails extends JFrame implements ActionListener {

    JTextField name,email,phone;
    JButton update;
    String roll;

    public ViewStudentDetails(String roll) {

        this.roll = roll;

        setTitle("My Details");
        setSize(400,300);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 245, 249));

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(320, 230));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("My Details", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16)); // default feel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // Name
        gbc.gridy++;
        card.add(new JLabel("Name"), gbc);
        gbc.gridx = 1;
        name = new JTextField();
        card.add(name, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Email"), gbc);
        gbc.gridx = 1;
        email = new JTextField();
        card.add(email, gbc);

        // Phone
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Phone"), gbc);
        gbc.gridx = 1;
        phone = new JTextField();
        card.add(phone, gbc);

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        update = new JButton("Confirm Changes");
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

        loadData();

        setVisible(true);
    }

    void loadData() {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM students WHERE roll_no=?");

            ps.setString(1, roll);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                name.setText(rs.getString("name"));
                email.setText(rs.getString("email"));
                phone.setText(rs.getString("phone"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE students SET name=?,email=?,phone=? WHERE roll_no=?");

            ps.setString(1,name.getText());
            ps.setString(2,email.getText());
            ps.setString(3,phone.getText());
            ps.setString(4,roll);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Updated Successfully");

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}