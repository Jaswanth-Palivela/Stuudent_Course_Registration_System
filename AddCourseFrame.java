import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class AddCourseFrame extends JFrame {

    JTextField nameField,idField,creditsField,semesterField,seatsField;

    public AddCourseFrame(){

        setTitle("Add Course");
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
        JLabel title = new JLabel("Add Course", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // Course Name
        gbc.gridy++;
        card.add(new JLabel("Course Name"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField();
        card.add(nameField, gbc);

        // Course ID
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Course ID"), gbc);
        gbc.gridx = 1;
        idField = new JTextField();
        card.add(idField, gbc);

        // Credits
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Credits"), gbc);
        gbc.gridx = 1;
        creditsField = new JTextField();
        card.add(creditsField, gbc);

        // Semester
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Semester"), gbc);
        gbc.gridx = 1;
        semesterField = new JTextField();
        card.add(semesterField, gbc);

        // Seats
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(new JLabel("Total Seats"), gbc);
        gbc.gridx = 1;
        seatsField = new JTextField();
        card.add(seatsField, gbc);

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton addBtn = new JButton("Add Course");
        addBtn.setBackground(new Color(52, 152, 219));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addBtn.setPreferredSize(new Dimension(200, 35));

        addBtn.addActionListener(e -> addCourse());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(addBtn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    private void addCourse(){

        try{

            Connection con = DBConnection.getConnection();

            String name = nameField.getText();
            String id = idField.getText();
            int credits = Integer.parseInt(creditsField.getText());
            int semester = Integer.parseInt(semesterField.getText());
            int seats = Integer.parseInt(seatsField.getText());

            PreparedStatement check = con.prepareStatement(
                    "SELECT * FROM courses WHERE course_id=?");

            check.setString(1,id);
            ResultSet rs = check.executeQuery();

            if(rs.next()){

                JOptionPane.showMessageDialog(this,"Course ID already exists");
                return;

            }

            PreparedStatement ps = con.prepareStatement(
            "INSERT INTO courses(course_id,name,credits,semester,total_seats,available_seats) VALUES(?,?,?,?,?,?)");

            ps.setString(1,id);
            ps.setString(2,name);
            ps.setInt(3,credits);
            ps.setInt(4,semester);
            ps.setInt(5,seats);
            ps.setInt(6,seats);

            ps.executeUpdate();

            con.commit();

            JOptionPane.showMessageDialog(this,"Course Added Successfully");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}