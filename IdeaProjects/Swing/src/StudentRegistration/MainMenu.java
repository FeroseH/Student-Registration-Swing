package StudentRegistration;
import javax.swing.*;
import java.awt.*;
public class MainMenu {
    public MainMenu() {
        JFrame frame = new JFrame("Student Registration");
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(3, 54, 73));

        Font labelFont = new Font("Georgia", Font.BOLD, 25);

        JLabel titleLabel = new JLabel("Student Registration");
        titleLabel.setBounds(55, 100, 400, 30);
        Main.setStyle(titleLabel, labelFont, Color.WHITE);

        JLabel titleLabel2 = new JLabel("Program");
        titleLabel2.setBounds(135, 130, 400, 30);
        Main.setStyle(titleLabel2, labelFont, Color.WHITE);
        /*
        JPanel titlePanel = new JPanel();
        titlePanel.setBounds(40, 95, 300, 40);
        titlePanel.setBackground(Color.BLACK);
        titlePanel.setLayout(null);
        */
        JButton registerButton = new JButton("Register A Student");
        registerButton.setBounds(90, 200, 200, 30);

        JButton removeButton = new JButton("Remove A Student");
        removeButton.setBounds(90, 250, 200, 30);

        JButton viewButton = new JButton("View All Students");
        viewButton.setBounds(90, 300, 200, 30);

        JButton searchButton = new JButton("Search A Student");
        searchButton.setBounds(90, 350, 200, 30);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(90, 400, 200, 30);

        registerButton.addActionListener(e ->{
            new addStudent();
            frame.dispose();
        });

        exitButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Exiting the program...");
            System.exit(0);
        });

        removeButton.addActionListener(e ->{
            if (Student.studentInfo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "There is no student to remove.", "Empty List", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            new removeStudents();
            frame.dispose();
        });

        viewButton.addActionListener(e ->{
            new viewStudents();
            frame.dispose();
        });

        searchButton.addActionListener(e ->{
            if (Student.studentInfo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "There is no student in the list.", "Empty List", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            new searchStudents();
            frame.dispose();
        });

        frame.add(titleLabel);
        frame.add(titleLabel2);
        //frame.add(titlePanel);
        frame.add(registerButton);
        frame.add(removeButton);
        frame.add(viewButton);
        frame.add(searchButton);
        frame.add(exitButton);
        frame.setVisible(true);
    }
}

