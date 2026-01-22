package StudentRegistration;
import javax.swing.*;
import java.awt.*;
public class searchStudents {
    public searchStudents() {
        JFrame frame = new JFrame("Search Student");
        frame.setSize(700, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(3, 54, 73));

        Font labelFont = new Font("Georgia", Font.BOLD, 25);
        Font labelFontSmall = new Font("Segoe UI", Font.BOLD, 12);

        JLabel title = new JLabel("Search Student");
        title.setBounds(250, 20, 200, 30);
        Main.setStyle(title,labelFont, Color.WHITE);

        JLabel searchLabel = new JLabel("Enter Student ID To Search: ");
        searchLabel.setBounds(260, 60, 200, 20);
        Main.setStyle(searchLabel, labelFontSmall, Color.WHITE);

        JTextField searchField = new JTextField();
        searchField.setBounds(220, 80, 240, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(220, 120, 100, 30);

        JButton exitButton = new JButton("Go Back");
        exitButton.setBounds(360, 120, 100, 30);

        searchField.addActionListener(e -> searchButton.doClick());

        searchButton.addActionListener(e -> {
            String inputID = searchField.getText().trim();

            if (!inputID.matches("\\d+")) {
                JOptionPane.showMessageDialog(frame, "Please input a valid integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idText = Integer.parseInt(inputID);

            if (Student.studentInfo.containsKey(idText)) {
                Student student = Student.studentInfo.get(idText);

                JPanel background = new JPanel();
                background.setBounds(20, 170, 650, 370);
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

                Font rowFont = new Font("Segoe UI", Font.PLAIN, 12);
                Color textColor = Color.BLACK;

                JLabel idLabel = new JLabel(String.valueOf(student.getID()));
                idLabel.setBounds(5, 50, 100, 20);

                JLabel nameLabel = new JLabel(student.getFullName());
                nameLabel.setBounds(110, 50, 170, 20);

                JLabel ageLabel = new JLabel(String.valueOf(student.getAge()));
                ageLabel.setBounds(300, 50, 50, 20);

                JLabel sexLabel = new JLabel(student.getSex());
                sexLabel.setBounds(400, 50, 100, 20);

                JLabel addressLabel = new JLabel(student.getAddress());
                addressLabel.setBounds(500, 50, 180, 20);

                // Styling
                JLabel[] labels = {id, name, age, sex, address, idLabel, nameLabel, ageLabel, sexLabel, addressLabel};
                for (JLabel lbl : labels) {
                    lbl.setFont(rowFont);
                    lbl.setForeground(textColor);
                    background.add(lbl);
                    background.add(line);
                }

                frame.add(background);
                frame.repaint();
            }
            else {
                JOptionPane.showMessageDialog(frame,
                        "Student with ID " + idText + " not found.",
                        "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        });

        exitButton.addActionListener(e -> {
                new MainMenu();
                frame.dispose();
            });

            frame.add(title);
            frame.add(searchLabel);
            frame.add(searchField);
            frame.add(searchButton);
            frame.add(exitButton);
            frame.setVisible(true);
        }
    }