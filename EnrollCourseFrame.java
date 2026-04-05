import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EnrollCourseFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    String rollNo;
    int semester;

    public EnrollCourseFrame(String rollNo, int semester) {

        this.rollNo = rollNo;
        this.semester = semester;

        setTitle("Select Course");
        setSize(800,500);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(new Color(240, 245, 249));

        // Header
        JLabel title = new JLabel("Select Courses for Enrollment", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        mainPanel.add(title, BorderLayout.NORTH);

        // Table model
        model = new DefaultTableModel(
                new Object[]{"Select","Course ID","Course Name","Credits","Seats Available"},0){

            public Class<?> getColumnClass(int column){
                return column == 0 ? Boolean.class : String.class;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(220, 240, 255));

        // Scroll pane with padding
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JButton enrollBtn = new JButton("Enroll Selected Courses");
        enrollBtn.setBackground(new Color(46, 204, 113));
        enrollBtn.setForeground(Color.WHITE);
        enrollBtn.setFocusPainted(false);

        enrollBtn.addActionListener(e -> enrollCourses());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(240, 245, 249));
        btnPanel.add(enrollBtn);

        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadCourses();

        setVisible(true);
    }

    void loadCourses(){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT course_id, name, credits, available_seats FROM courses WHERE semester=?"
            );

            ps.setInt(1, semester);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        false,
                        rs.getString("course_id"),
                        rs.getString("name"),
                        rs.getString("credits"),
                        rs.getInt("available_seats")
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void enrollCourses(){

        try{

            Connection con = DBConnection.getConnection();

            for(int i=0;i<table.getRowCount();i++){

                Boolean selected = (Boolean) table.getValueAt(i,0);

                if(selected != null && selected){

                    String courseId = table.getValueAt(i,1).toString();

                    PreparedStatement check = con.prepareStatement(
                            "SELECT * FROM enrollments WHERE roll_no=? AND course_id=?"
                    );

                    check.setString(1,rollNo);
                    check.setString(2,courseId);

                    ResultSet rs = check.executeQuery();

                    if(rs.next()){
                        continue;
                    }

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO enrollments(roll_no,course_id) VALUES (?,?)"
                    );

                    ps.setString(1,rollNo);
                    ps.setString(2,courseId);

                    ps.executeUpdate();

                    PreparedStatement updateSeats = con.prepareStatement(
                            "UPDATE courses SET available_seats = available_seats - 1 WHERE course_id=?"
                    );

                    updateSeats.setString(1,courseId);
                    updateSeats.executeUpdate();
                }
            }

            JOptionPane.showMessageDialog(this,"Enrollment Successful");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}