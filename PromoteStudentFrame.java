import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class PromoteStudentFrame extends JFrame{

    JTextField roll;

    public PromoteStudentFrame(){

        setTitle("Promote Semester");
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
        JLabel title = new JLabel("Promote Student", SwingConstants.CENTER);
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

        JButton btn = new JButton("Promote");
        btn.setBackground(new Color(46, 204, 113)); // green action
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);

        btn.addActionListener(e->promote());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(btn);

        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    void promote(){

        try{

            Connection con=DBConnection.getConnection();

            String sql="UPDATE students SET semester=semester+1 WHERE roll_no=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,roll.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Promoted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}