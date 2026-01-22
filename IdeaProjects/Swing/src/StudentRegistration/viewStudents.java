package StudentRegistration;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class viewStudents {
    public viewStudents() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("View All Students");
            frame.setSize(700, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);
            frame.getContentPane().setBackground(new Color(3, 53, 73));

            Font titleFont = new Font("Georgia", Font.BOLD, 20);
            Font listFont = new Font("Segoe UI", Font.PLAIN, 12);

            JLabel titleLabel = new JLabel("Registered Students");
            titleLabel.setBounds(250, 20, 250, 25);
            Main.setStyle(titleLabel, titleFont, Color.WHITE);

            JPanel background = new JPanel();
            background.setBounds(20, 50, 650, 450);
            background.setBackground(Color.WHITE);
            background.setLayout(null);

            JLabel id = new JLabel("Student ID");
            id.setBounds(5, 10, 100, 20);
            id.setForeground(Color.BLACK);

            JLabel name = new JLabel("Name");
            name.setBounds(110, 10, 200, 20);
            name.setForeground(Color.BLACK);

            JLabel age = new JLabel("Age");
            age.setBounds(300, 10, 100, 20);
            age.setForeground(Color.BLACK);

            JLabel sex = new JLabel("Sex");
            sex.setBounds(400, 10, 100, 20);
            sex.setForeground(Color.BLACK);

            JLabel address = new JLabel("Address");
            address.setBounds(500, 10, 100, 20);
            address.setForeground(Color.BLACK);

            JPanel line = new JPanel();
            line.setBounds(0, 40, 700, 5);
            line.setBackground(Color.BLACK);

            JButton back = new JButton("Go back");
            back.setBounds(300, 520, 100, 30);
            back.addActionListener(e ->{
                frame.dispose();
                new MainMenu();
            });

            int y = 50;

            if (Student.studentInfo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "There is no student in the list.", "Empty List", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            for (Student s : Student.studentInfo.values()) {
                JLabel idLabel = new JLabel(String.valueOf(s.getID()));
                idLabel.setBounds(5, y, 100, 20);

                JLabel fullName = new JLabel(s.getFullName());
                fullName.setBounds(110, y, 200, 20);

                JLabel ageLabel = new JLabel(String.valueOf(s.getAge()));
                ageLabel.setBounds(300, y, 100, 20);

                JLabel sexLabel = new JLabel(s.getSex());
                sexLabel.setBounds(400, y, 100, 20);

                JLabel addressLabel = new JLabel(s.getAddress());
                addressLabel.setBounds(500, y, 100, 20);

                background.add(idLabel);
                background.add(fullName);
                background.add(ageLabel);
                background.add(sexLabel);
                background.add(addressLabel);
                y = y+25;
            }

            frame.add(titleLabel);
            background.add(id);
            background.add(name);
            background.add(age);
            background.add(sex);
            background.add(address);
            background.add(line);
            frame.add(background);
            frame.add(back);
            frame.setVisible(true);
        });
    }
}