import javax.swing.*;
import java.awt.*;

public class TrySwing {
    public TrySwing() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Student Register");
            frame.setSize(400, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);
            frame.getContentPane().setBackground(Color.PINK);

            Font labelFont = new Font("Times New Roman", Font.BOLD, 15);
            Font headingFont = new Font("Times New Roman", Font.BOLD, 20);

            JLabel prompt = new JLabel("Student Register");
            prompt.setFont(headingFont);
            prompt.setBounds(130, 40, 150, 30);

            //for name
            JLabel firstnameLabel = new JLabel("First Name: ");
            firstnameLabel.setBounds(30, 100, 90, 25);
            firstnameLabel.setFont(labelFont);
            JTextField firstnameField = new JTextField();
            firstnameField.setBounds(160, 100, 180, 25);

            JLabel middlenameLabel = new JLabel("Middle Name: ");
            middlenameLabel.setBounds(30, 150, 120, 25);
            middlenameLabel.setFont(labelFont);
            JTextField middlenameField = new JTextField();
            middlenameField.setBounds(160, 150, 180, 25);

            JLabel lastnameLabel = new JLabel("Last Name: ");
            lastnameLabel.setBounds(30, 200, 90, 25);
            lastnameLabel.setFont(labelFont);
            JTextField lastnameField = new JTextField();
            lastnameField.setBounds(160, 200, 180, 25);

            JLabel ageLabel = new JLabel("Age: ");
            ageLabel.setBounds(30, 250, 90, 25);
            ageLabel.setFont(labelFont);
            JTextField ageField = new JTextField();
            ageField.setBounds(160, 250, 180, 25);

            JLabel studentIDLabel = new JLabel("Student ID: ");
            studentIDLabel.setBounds(30, 300, 90, 25);
            studentIDLabel.setFont(labelFont);
            JTextField studentIDField = new JTextField();
            studentIDField.setBounds(160, 300, 180, 25);

            JLabel bdayLabel = new JLabel("Birth date (M/D/Y): ");
            bdayLabel.setBounds(30, 350, 140, 25);
            bdayLabel.setFont(labelFont);
            JTextField bdayField = new JTextField();
            bdayField.setBounds(160, 350, 180, 25);

            JButton loginButton = new JButton("Login");
            loginButton.setFont(labelFont);
            loginButton.setBounds(150, 400, 80, 30);
            loginButton.setBackground(Color.WHITE);

            firstnameField.addActionListener(e -> middlenameField.requestFocus());
            middlenameField.addActionListener(e -> lastnameField.requestFocus());
            lastnameField.addActionListener(e -> ageField.requestFocus());
            ageField.addActionListener(e -> studentIDField.requestFocus());
            studentIDField.addActionListener(e -> bdayField.requestFocus());
            bdayField.addActionListener(e -> loginButton.doClick()); // Presses the button

            loginButton.addActionListener(e -> {
                String firstName = firstnameField.getText();
                String middleName = middlenameField.getText();
                String lastName = lastnameField.getText();
                String ageText = ageField.getText(); // Get the input as a String
                int age = Integer.parseInt(ageText); // Convert it to an int

                String studentIDText = studentIDField.getText().trim();
                /*
                if (studentIDText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Student ID is required.", "Missing Info", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                 */
                int studentID = Integer.parseInt(studentIDText);

                String bday = bdayField.getText();
                if (!bday.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    JOptionPane.showMessageDialog(frame, "Please enter birthday in MM/DD/YYYY format.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (firstName.isEmpty() || middleName.isEmpty() || lastName.isEmpty() ||
                        ageText.isEmpty() || studentIDText.isEmpty() || bday.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in all fields.", "Missing Information", JOptionPane.ERROR_MESSAGE);
                    return; // Stop the rest of the code from running
                }

                Student student = new Student(firstName, middleName, lastName, age, studentID, bday);
                new studentDetails(student); // Show the details screen
                frame.dispose(); // Close the registration form
            });

            frame.add(prompt);

            frame.add(firstnameLabel);
            frame.add(firstnameField);
            frame.add(middlenameLabel);
            frame.add(middlenameField);
            frame.add(lastnameLabel);
            frame.add(lastnameField);
            frame.add(studentIDLabel);
            frame.add(ageLabel);
            frame.add(ageField);
            frame.add(studentIDLabel);
            frame.add(studentIDField);
            frame.add(bdayLabel);
            frame.add(bdayField);
            frame.add(loginButton);

            frame.setVisible(true);
        });
    }
}

