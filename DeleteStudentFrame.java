import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class DeleteStudentFrame extends JFrame{

    JTextField roll;

    public DeleteStudentFrame(){

        setTitle("Delete Student");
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
        JLabel title = new JLabel("Delete Student", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16)); // default feel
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

        // Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton del = new JButton("Delete");
        del.setBackground(new Color(231, 76, 60));
        del.setForeground(Color.WHITE);
        del.setFocusPainted(false);

        del.addActionListener(e->deleteStudent());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(del);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    void deleteStudent(){

        try{

            Connection con=DBConnection.getConnection();

            String sql="DELETE FROM students WHERE roll_no=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,roll.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}