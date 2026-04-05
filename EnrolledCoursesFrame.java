import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EnrolledCoursesFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    String rollNo;

    public EnrolledCoursesFrame(String rollNo) {

        this.rollNo = rollNo;

        setTitle("My Enrolled Courses");
        setSize(750,450);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(new Color(240, 245, 249));

        // Header
        JLabel title = new JLabel("My Enrolled Courses", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        mainPanel.add(title, BorderLayout.NORTH);

        // Table model
        model = new DefaultTableModel(
                new Object[]{"Course ID","Course Name","Credits","Semester"},0
        );

        table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(220, 240, 255));

        // Scroll pane with padding
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        loadEnrolledCourses();

        setVisible(true);
    }

    void loadEnrolledCourses(){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(

                "SELECT c.course_id, c.name, c.credits, c.semester " +
                "FROM courses c JOIN enrollments e " +
                "ON c.course_id = e.course_id " +
                "WHERE e.roll_no=?"
            );

            ps.setString(1, rollNo);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getString("course_id"),
                        rs.getString("name"),
                        rs.getString("credits"),
                        rs.getInt("semester")
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}