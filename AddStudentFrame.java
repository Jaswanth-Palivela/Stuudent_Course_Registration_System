import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class AddStudentFrame extends JFrame {

    JTextField roll,name,email,phone,sem;

    public AddStudentFrame(){

        setTitle("Add Student");
        setSize(450,400);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 245, 249));

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(350, 320));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Add Student", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // Roll No
        gbc.gridy++;
        card.add(new JLabel("Roll No"), gbc);
        gbc.gridx = 1;
        roll = new JTextField();
        card.add(roll, gbc);

        // Name
        gbc.gridx = 0;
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

        // Semester
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Semester"), gbc);
        gbc.gridx = 1;
        sem = new JTextField();
        card.add(sem, gbc);

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton addBtn = new JButton("Add Student");
        addBtn.setBackground(new Color(52, 152, 219));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addBtn.setPreferredSize(new Dimension(200, 35));

        addBtn.addActionListener(e->addStudent());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(addBtn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    void addStudent(){

        try{

            Connection con=DBConnection.getConnection();

            String sql="INSERT INTO students VALUES(?,?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,roll.getText());
            ps.setString(2,name.getText());
            ps.setString(3,email.getText());
            ps.setString(4,phone.getText());
            ps.setInt(5,Integer.parseInt(sem.getText()));
            ps.setString(6,"123");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Student Added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}