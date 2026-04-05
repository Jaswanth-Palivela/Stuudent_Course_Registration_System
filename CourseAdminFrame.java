import java.awt.*;
import javax.swing.*;

public class CourseAdminFrame extends JFrame {

    public CourseAdminFrame() {

        setTitle("Course Management");
        setSize(450,350);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(new Color(240, 245, 249));

        // Header
        JLabel title = new JLabel("Course Management Panel", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18)); // keeping default style feel
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        mainPanel.add(title, BorderLayout.NORTH);

        // Card panel
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new GridLayout(2,1,15,15));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        JButton addCourse = new JButton("Add Course");
        JButton viewCourses = new JButton("View Courses");

        // Style buttons
        styleButton(addCourse);
        styleButton(viewCourses);

        cardPanel.add(addCourse);
        cardPanel.add(viewCourses);

        mainPanel.add(cardPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // 🎨 Button styling
    private void styleButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(200, 40));
    }
}