import java.awt.*;
import javax.swing.*;

public class AdminFrame extends JFrame {

    public AdminFrame(){

        setTitle("Admin Dashboard");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 245, 249));

        // Header
        JLabel title = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        mainPanel.add(title, BorderLayout.NORTH);

        // Card panel
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new GridLayout(6, 1, 10, 10));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Buttons
        JButton addStudent = createStyledButton("Add Student");
        JButton deleteStudent = createStyledButton("Delete Student");
        JButton promote = createStyledButton("Auto Promote Semester");
        JButton course = createStyledButton("Course Management");
        JButton viewStudents = createStyledButton("View Students");
        JButton logout = createStyledButton("Logout");

        // Add buttons to panel
        cardPanel.add(addStudent);
        cardPanel.add(deleteStudent);
        cardPanel.add(promote);
        cardPanel.add(course);
        cardPanel.add(viewStudents);
        cardPanel.add(logout);

        mainPanel.add(cardPanel, BorderLayout.CENTER);

        add(mainPanel);

        /* Button Actions (UNCHANGED) */

        addStudent.addActionListener(e -> new AddStudentFrame());
        deleteStudent.addActionListener(e -> new DeleteStudentFrame());
        promote.addActionListener(e -> new PromoteStudentFrame());
        course.addActionListener(e -> new CourseManagementFrame());
        viewStudents.addActionListener(e -> new ViewStudentsFrame());

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    // 🎨 Common Styled Button
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(200, 40));
        return btn;
    }
}