import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Registration");
            frame.setSize(400, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);
            frame.getContentPane().setBackground(Color.PINK);

            //method for font style
            Font labelFont = new Font("Times New Roman", Font.BOLD, 15);
            Font headingFont = new Font("Times New Roman", Font.BOLD, 20);

            JLabel studentTitle = new JLabel("Student Registration Form");
            studentTitle.setFont(headingFont);
            studentTitle.setBounds(75, 120, 300, 30);

            JButton register = new JButton("Register");
            register.setFont(labelFont);
            register.setBounds(90, 200, 200, 30);

            JButton back = new JButton("Exit");
            back.setFont(labelFont);
            back.setBounds(90, 260, 200, 30);

            register.addActionListener(e -> {
                new TrySwing();
                frame.dispose();
            });

            back.addActionListener(e ->{
                System.exit(0);
            });

            frame.add(studentTitle);
            frame.add(register);
            frame.add(back);
            frame.setVisible(true);
        });
    }
}