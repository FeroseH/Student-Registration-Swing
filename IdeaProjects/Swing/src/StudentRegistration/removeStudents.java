package StudentRegistration;
import java.util.*;
import javax.swing.*;
import java.awt.*;
public class removeStudents {
    public removeStudents() {
        JFrame frame = new JFrame("Remove Student");
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(3, 54, 73));

        Font labelFont = new Font("Georgia", Font.BOLD, 25);
        Font labelFontSmall = new Font("Segoe UI", Font.BOLD, 12);

        JLabel title = new JLabel("Remove Student");
        title.setBounds(80, 120, 300, 30);
        Main.setStyle(title, labelFont, Color.WHITE);

        JLabel removeLabel = new JLabel("Enter Student ID To Remove:");
        removeLabel.setBounds(60, 200, 200, 20);
        Main.setStyle(removeLabel, labelFontSmall, Color.WHITE);

        JTextField removeField = new JTextField();
        removeField.setBounds(60, 230, 260, 30);

        JButton removeButton = new JButton("Remove");
        removeButton.setBounds(120, 320, 130, 30);

        JButton backButton = new JButton("Go Back");
        backButton.setBounds(120, 370, 130, 30);

        backButton.addActionListener(e -> {
            frame.dispose();
            new MainMenu();
        });

        removeField.addActionListener(e -> removeButton.doClick());

        removeButton.addActionListener(e -> {
            String removeStudentText = removeField.getText();

            if (!removeStudentText.matches("\\d+")) {
                JOptionPane.showMessageDialog(frame, "Student ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idToRemove = Integer.parseInt(removeStudentText);

            if (Student.studentInfo.containsKey(idToRemove)) {
                Student remove = Student.studentInfo.remove(idToRemove);
                JOptionPane.showMessageDialog(frame, remove.getFullName() + " has been successfully removed!", "Student Removed", JOptionPane.INFORMATION_MESSAGE);
            }
            else {
                JOptionPane.showMessageDialog(frame, "Student ID: " + idToRemove + " not found.", "Removal Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            new MainMenu();
            frame.dispose();
        });

        frame.add(title);
        frame.add(removeLabel);
        frame.add(removeField);
        frame.add(removeButton);
        frame.add(backButton);
        frame.setVisible(true);
    }
}
