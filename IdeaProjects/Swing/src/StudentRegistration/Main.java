package StudentRegistration;
import javax.swing.*;
import java.awt.*;
public class Main {
    public static void main(String[] args) {
        Student.initializeStudent();
        SwingUtilities.invokeLater(() ->  new MainMenu());
        }

    public static void setStyle(JComponent component, Font font, Color color) {
        component.setFont(font);
        component.setForeground(Color.WHITE);
    }
}
