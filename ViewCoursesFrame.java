import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewCoursesFrame extends JFrame {

    JTable table;

    public ViewCoursesFrame(){

        setTitle("Courses");
        setSize(750,450);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(new Color(240, 245, 249));

        // Header
        JLabel title = new JLabel("All Courses", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18)); // default feel
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        mainPanel.add(title, BorderLayout.NORTH);

        // Table
        table = new JTable();
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(220, 240, 255));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        loadCourses();

        setVisible(true);
    }

    private void loadCourses(){

        try{

            Connection con = DBConnection.getConnection();

            String[] columns = {
                    "ID","Name","Credits","Semester","Total Seats","Available Seats"
            };

            DefaultTableModel model = new DefaultTableModel(columns,0);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM courses");

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getString("course_id"),
                        rs.getString("name"),
                        rs.getInt("credits"),
                        rs.getInt("semester"),
                        rs.getInt("total_seats"),
                        rs.getInt("available_seats")
                });

            }

            table.setModel(model);

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}