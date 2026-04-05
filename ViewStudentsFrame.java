import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewStudentsFrame extends JFrame{

    JTable table;
    DefaultTableModel model;

    public ViewStudentsFrame(){

        setTitle("Students");
        setSize(750,450);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(new Color(240, 245, 249));

        // Header
        JLabel title = new JLabel("All Students", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        mainPanel.add(title, BorderLayout.NORTH);

        // Table model
        model=new DefaultTableModel();

        model.addColumn("Roll");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Phone");
        model.addColumn("Semester");

        table=new JTable(model);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(220, 240, 255));

        // Scroll pane with padding
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        mainPanel.add(scrollPane,BorderLayout.CENTER);

        add(mainPanel);

        loadStudents();

        setVisible(true);
    }

    void loadStudents(){

        try{

            Connection con=DBConnection.getConnection();

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery("SELECT * FROM students");

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("semester")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}