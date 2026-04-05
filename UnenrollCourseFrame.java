import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class UnenrollCourseFrame extends JFrame implements ActionListener {

    String rollNo;

    JTextField courseIdField;
    JButton removeBtn;

    public UnenrollCourseFrame(String rollNo) {

        this.rollNo = rollNo;

        setTitle("Unenroll Course");
        setSize(400,250);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 245, 249));

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(300, 180));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Unenroll Course", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16)); // default feel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // Course ID
        gbc.gridy++;
        card.add(new JLabel("Course ID"), gbc);
        gbc.gridx = 1;
        courseIdField = new JTextField();
        card.add(courseIdField, gbc);

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        removeBtn = new JButton("Remove Course");
        removeBtn.setBackground(new Color(231, 76, 60)); // red action
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setFocusPainted(false);

        removeBtn.addActionListener(this);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(removeBtn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String courseId = courseIdField.getText().trim();

        if(courseId.isEmpty()){
            JOptionPane.showMessageDialog(this,"Enter Course ID");
            return;
        }

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM enrollments WHERE roll_no=? AND course_id=?"
            );

            check.setString(1, rollNo);
            check.setString(2, courseId);

            ResultSet rs = check.executeQuery();

            if(!rs.next()){
                JOptionPane.showMessageDialog(this,"Course not enrolled");
                return;
            }

            PreparedStatement delete = con.prepareStatement(
                "DELETE FROM enrollments WHERE roll_no=? AND course_id=?"
            );

            delete.setString(1, rollNo);
            delete.setString(2, courseId);

            delete.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                "UPDATE courses SET available_seats = available_seats + 1 WHERE course_id=?"
            );

            update.setString(1, courseId);
            update.executeUpdate();

            JOptionPane.showMessageDialog(this,"Course removed successfully");

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}