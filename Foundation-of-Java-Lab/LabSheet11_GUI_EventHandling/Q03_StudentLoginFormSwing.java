import javax.swing.*;
import java.awt.*;

// Q3. Student Login Form - Swing (predefined credentials: admin / 1234)
public class Q03_StudentLoginFormSwing {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Student Login");
            frame.setSize(350, 220);
            frame.setLayout(new GridLayout(3, 2, 10, 15));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTextField userField = new JTextField();
            JPasswordField passField = new JPasswordField();
            JButton login = new JButton("Login");
            JButton reset = new JButton("Reset");

            frame.add(new JLabel("  Username:"));
            frame.add(userField);
            frame.add(new JLabel("  Password:"));
            frame.add(passField);
            frame.add(login);
            frame.add(reset);

            login.addActionListener(e -> {
                String u = userField.getText().trim();
                String p = new String(passField.getPassword());

                if (u.isEmpty() || p.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter username and password.",
                            "Input Error", JOptionPane.WARNING_MESSAGE);
                } else if (u.equals(USERNAME) && p.equals(PASSWORD)) {
                    JOptionPane.showMessageDialog(frame, "Login Successful! Welcome " + u,
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password.",
                            "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            });

            reset.addActionListener(e -> {
                userField.setText("");
                passField.setText("");
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
