package StudentRegistration;
import javax.swing.*;
import java.awt.*;

public class addStudent {
    public addStudent() {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Student Registration");
            frame.setSize(400, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);
            frame.getContentPane().setBackground(new Color(3, 54, 73));
            Font labelFont = new Font("Georgia", Font.BOLD, 20);
            Font labelFontSmall = new Font("Segoe UI", Font.BOLD, 12);

            JLabel registerLabel = new JLabel("Student Registration Form");
            registerLabel.setBounds(50, 30, 300, 25);
            Main.setStyle(registerLabel, labelFont, Color.WHITE);

            JLabel studentID = new JLabel("Student ID: " + Student.getNextID());
            studentID.setBounds(130, 60, 200, 15);
            Main.setStyle(studentID, labelFontSmall, Color.WHITE);

            JLabel firstName = new JLabel("First Name: ");
            firstName.setBounds(75, 90, 100, 15);
            Main.setStyle(firstName, labelFontSmall, Color.WHITE);
            JTextField firstNameField = new JTextField();
            firstNameField.setBounds(75, 110, 230, 25);

            JLabel middleInitial = new JLabel("Middle Name: ");
            middleInitial.setBounds(75, 140, 100, 15);
            Main.setStyle(middleInitial, labelFontSmall, Color.WHITE);
            JTextField middleInitialField = new JTextField();
            middleInitialField.setBounds(75, 160, 230, 25);

            JLabel lastName = new JLabel("Last Name: ");
            lastName.setBounds(75, 190, 100, 15);
            Main.setStyle(lastName, labelFontSmall, Color.WHITE);
            JTextField lastNameField = new JTextField();
            lastNameField.setBounds(75, 210, 230, 25);

            JLabel ageLabel = new JLabel("Age: ");
            ageLabel.setBounds(75, 240, 100, 15);
            Main.setStyle(ageLabel, labelFontSmall, Color.WHITE);
            JTextField ageField = new JTextField();
            ageField.setBounds(75, 260, 230, 25);

            JLabel sexLabel = new JLabel("Sex: ");
            sexLabel.setBounds(75, 290, 100, 15);
            Main.setStyle(sexLabel, labelFontSmall, Color.WHITE);
            JTextField sexField = new JTextField();
            sexField.setBounds(75, 310, 230, 25);

            JLabel addressLabel = new JLabel("Address: ");
            addressLabel.setBounds(75, 340, 100, 15);
            Main.setStyle(addressLabel, labelFontSmall, Color.WHITE);
            JTextField addressField = new JTextField();
            addressField.setBounds(75, 360, 230, 25);

            JButton register = new JButton("Register");
            register.setBounds(110, 420, 150, 30);

            JButton back = new JButton("Go back");
            back.setBounds(110, 470, 150, 30);

            back.addActionListener(e -> {
                frame.dispose();
                new MainMenu();
            });

            firstNameField.addActionListener(e -> middleInitialField.requestFocus());
            middleInitialField.addActionListener(e -> lastNameField.requestFocus());
            lastNameField.addActionListener(e -> ageField.requestFocus());
            ageField.addActionListener(e -> sexField.requestFocus());
            sexField.addActionListener(e -> addressField.requestFocus());
            addressField.addActionListener(e -> register.doClick());

            register.addActionListener(e ->{
                int studentId = Student.getNextID();
                String firstname = firstNameField.getText();
                String middleI = middleInitialField.getText();
                String lastname = lastNameField.getText();
                String ageText = ageField.getText().trim();
                String sexText = sexField.getText().toUpperCase().trim();
                String address = addressField.getText();

                if (firstname.isEmpty() || middleI.isEmpty() || lastname.isEmpty() || ageText.isEmpty() || sexText.isEmpty() || address.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill up all the fields", "Invalid", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!ageText.matches("\\d+")) {
                    JOptionPane.showMessageDialog(frame, "Age must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int age = Integer.parseInt(ageText);

                if (!sexText.equals("M") && !sexText.equals("F")) {
                    JOptionPane.showMessageDialog(frame, "Please enter either 'M' or 'F' for sex.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Student student = new Student(firstname, middleI, lastname, age, sexText, address);
                Student.studentInfo.put(studentId, student);
                JOptionPane.showMessageDialog(frame, "Student registered successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                new MainMenu();
                frame.dispose();
        });

            frame.add(registerLabel);
            frame.add(studentID);
            frame.add(firstName);
            frame.add(firstNameField);
            frame.add(middleInitial);
            frame.add(middleInitialField);
            frame.add(lastName);
            frame.add(lastNameField);
            frame.add(ageLabel);
            frame.add(ageField);
            frame.add(sexLabel);
            frame.add(sexField);
            frame.add(addressLabel);
            frame.add(addressField);
            frame.add(register);
            frame.add(back);
            frame.setVisible(true);
        });
    }
}
