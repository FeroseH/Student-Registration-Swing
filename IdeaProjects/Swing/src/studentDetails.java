import javax.swing.*;
import java.awt.*;

public class studentDetails {
    public studentDetails(Student student) {
        JFrame frame = new JFrame("Student Details");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.PINK);

        Font labelFont = new Font("Times New Roman", Font.BOLD, 15);
        Font headingFont = new Font("Times New Roman", Font.BOLD, 20);

        JLabel title = new JLabel("Registered Student Info");
        title.setFont(headingFont);
        title.setBounds(90, 40, 250, 30);
        frame.add(title);

        // Labels for each field
        JLabel nameLabel = new JLabel("First Name: " + student.getFirstName());
        nameLabel.setFont(labelFont);
        nameLabel.setBounds(30, 100, 300, 25);
        frame.add(nameLabel);

        JLabel middleLabel = new JLabel("Middle Name: " + student.getMiddleName());
        middleLabel.setFont(labelFont);
        middleLabel.setBounds(30, 140, 300, 25);
        frame.add(middleLabel);

        JLabel lastLabel = new JLabel("Last Name: " + student.getLastName());
        lastLabel.setFont(labelFont);
        lastLabel.setBounds(30, 180, 300, 25);
        frame.add(lastLabel);

        JLabel ageLabel = new JLabel("Age: " + student.getAge());
        ageLabel.setFont(labelFont);
        ageLabel.setBounds(30, 220, 300, 25);
        frame.add(ageLabel);

        JLabel idLabel = new JLabel("Student ID: " + student.getStudentID());
        idLabel.setFont(labelFont);
        idLabel.setBounds(30, 260, 300, 25);
        frame.add(idLabel);

        JLabel bdayLabel = new JLabel("Birth Date: " + student.getBday());
        bdayLabel.setFont(labelFont);
        bdayLabel.setBounds(30, 300, 300, 25);
        frame.add(bdayLabel);

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(labelFont);
        exitButton.setBounds(150, 370, 100, 30);
        exitButton.setBackground(Color.WHITE);
        exitButton.addActionListener(e -> System.exit(0));
        frame.add(exitButton);

        frame.setVisible(true);
    }
}