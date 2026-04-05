import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class DeleteCourseFrame extends JFrame{

    JTextField id;

    public DeleteCourseFrame(){

        setTitle("Delete Course");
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
        JLabel title = new JLabel("Delete Course", SwingConstants.CENTER);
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
        id = new JTextField();
        card.add(id, gbc);

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton btn = new JButton("Delete");
        btn.setBackground(new Color(231, 76, 60)); // red for delete
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);

        btn.addActionListener(e->deleteCourse());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(btn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    void deleteCourse(){

        try{

            Connection con=DBConnection.getConnection();

            String sql="DELETE FROM courses WHERE course_id=?";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,id.getText());

            int rows=ps.executeUpdate();

            if(rows>0)
                JOptionPane.showMessageDialog(this,"Course deleted");
            else
                JOptionPane.showMessageDialog(this,"Course not found");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}