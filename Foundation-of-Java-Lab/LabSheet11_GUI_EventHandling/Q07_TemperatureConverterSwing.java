import javax.swing.*;
import java.awt.*;

// Q7. Temperature Converter - Swing
// F = (C * 9/5) + 32     C = (F - 32) * 5/9
public class Q07_TemperatureConverterSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Temperature Converter");
            frame.setSize(380, 280);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(5, 2, 10, 12));

            JTextField tempField = new JTextField();
            JRadioButton c2f = new JRadioButton("Celsius to Fahrenheit", true);
            JRadioButton f2c = new JRadioButton("Fahrenheit to Celsius");
            ButtonGroup group = new ButtonGroup();
            group.add(c2f);
            group.add(f2c);

            JButton convert = new JButton("Convert");
            JButton clear = new JButton("Clear");
            JLabel result = new JLabel("");

            frame.add(new JLabel("  Temperature:"));  frame.add(tempField);
            frame.add(c2f);                           frame.add(f2c);
            frame.add(convert);                       frame.add(clear);
            frame.add(new JLabel("  Result:"));       frame.add(result);

            convert.addActionListener(e -> {
                try {
                    double t = Double.parseDouble(tempField.getText().trim());
                    if (c2f.isSelected()) {
                        double f = (t * 9 / 5) + 32;
                        result.setText(String.format("%.2f °F", f));
                    } else {
                        double c = (t - 32) * 5 / 9;
                        result.setText(String.format("%.2f °C", c));
                    }
                } catch (NumberFormatException ex) {
                    result.setText("");
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }
            });

            clear.addActionListener(e -> {
                tempField.setText("");
                result.setText("");
                c2f.setSelected(true);
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
