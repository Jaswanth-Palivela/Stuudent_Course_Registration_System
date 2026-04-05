import java.awt.*;
import javax.swing.*;

public class SemesterSelectionFrame extends JFrame {

    String rollNo;

    public SemesterSelectionFrame(String rollNo) {

        this.rollNo = rollNo;

        setTitle("Select Semester");
        setSize(400,250);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 245, 249));

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(280, 180));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel label = new JLabel("Select Semester", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16)); // default feel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(label, gbc);

        gbc.gridwidth = 1;

        // ComboBox
        gbc.gridy++;
        gbc.gridx = 0;

        String[] semesters = {
                "1","2","3","4","5","6","7","8"
        };

        JComboBox<String> semesterBox = new JComboBox<>(semesters);
        gbc.gridwidth = 2;
        card.add(semesterBox, gbc);

        // Button
        gbc.gridy++;
        JButton nextBtn = new JButton("Next");
        nextBtn.setBackground(new Color(52, 152, 219));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFocusPainted(false);

        nextBtn.addActionListener(e -> {

            int semester = Integer.parseInt(
                    semesterBox.getSelectedItem().toString()
            );

            new EnrollCourseFrame(rollNo, semester);

            dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(nextBtn);

        gbc.gridwidth = 2;
        card.add(btnPanel, gbc);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }
}