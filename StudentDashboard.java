import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StudentDashboard extends JFrame implements ActionListener {

    String rollNo;

    JButton viewDetailsBtn;
    JButton viewCoursesBtn;
    JButton enrollCourseBtn;
    JButton enrolledCoursesBtn;
    JButton unenrollBtn;
    JButton changePasswordBtn;
    JButton logoutBtn;

    public StudentDashboard(String rollNo) {

        this.rollNo = rollNo;

        setTitle("Student Dashboard");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 245, 249));
        mainPanel.setLayout(new BorderLayout(10, 10));

        // Header
        JLabel header = new JLabel("Welcome, " + rollNo, SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        mainPanel.add(header, BorderLayout.NORTH);

        // Card panel for buttons
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        cardPanel.setLayout(new GridLayout(7, 1, 10, 10));

        // Create buttons
        viewDetailsBtn = createStyledButton("View My Details");
        viewCoursesBtn = createStyledButton("View All Courses");
        enrollCourseBtn = createStyledButton("Enroll Course");
        enrolledCoursesBtn = createStyledButton("My Enrolled Courses");
        unenrollBtn = createStyledButton("Unenroll Course");
        changePasswordBtn = createStyledButton("Change Password");
        logoutBtn = createStyledButton("Logout");

        // Add buttons
        cardPanel.add(viewDetailsBtn);
        cardPanel.add(viewCoursesBtn);
        cardPanel.add(enrollCourseBtn);
        cardPanel.add(enrolledCoursesBtn);
        cardPanel.add(unenrollBtn);
        cardPanel.add(changePasswordBtn);
        cardPanel.add(logoutBtn);

        mainPanel.add(cardPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Listeners (UNCHANGED)
        viewDetailsBtn.addActionListener(this);
        viewCoursesBtn.addActionListener(this);
        enrollCourseBtn.addActionListener(this);
        enrolledCoursesBtn.addActionListener(this);
        unenrollBtn.addActionListener(this);
        changePasswordBtn.addActionListener(this);
        logoutBtn.addActionListener(this);

        setVisible(true);
    }

    // 🎨 Styled Button Method (UI only)
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(200, 40));
        return btn;
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == viewDetailsBtn)
        {
            new ViewStudentDetails(rollNo).setVisible(true);
        }

        else if(e.getSource() == viewCoursesBtn)
        {
            new ViewCoursesFrame().setVisible(true);
        }

        else if(e.getSource() == enrollCourseBtn)
        {
            new SemesterSelectionFrame(rollNo);
        }

        else if(e.getSource() == enrolledCoursesBtn)
        {
            new EnrolledCoursesFrame(rollNo).setVisible(true);
        }

        else if(e.getSource() == unenrollBtn)
        {
            new UnenrollCourseFrame(rollNo).setVisible(true);
        }

        else if(e.getSource() == changePasswordBtn)
        {
            new ChangePasswordFrame(rollNo).setVisible(true);
        }

        else if(e.getSource() == logoutBtn)
        {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }
}