import javax.swing.*;
import java.awt.*;

// Q4. Student Marksheet GUI - Swing
public class Q04_StudentMarksheetSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Student Marksheet");
            frame.setSize(380, 420);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(10, 10));

            String[] subjects = {"English", "Mathematics", "Java", "DBMS", "Computer Networks"};
            JTextField[] fields = new JTextField[subjects.length];

            JPanel inputPanel = new JPanel(new GridLayout(subjects.length, 2, 10, 10));
            inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
            for (int i = 0; i < subjects.length; i++) {
                inputPanel.add(new JLabel(subjects[i] + " (out of 100):"));
                fields[i] = new JTextField();
                inputPanel.add(fields[i]);
            }

            JButton calc = new JButton("Calculate Result");
            JTextArea resultArea = new JTextArea(6, 25);
            resultArea.setEditable(false);

            JPanel bottom = new JPanel(new BorderLayout(5, 5));
            bottom.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
            bottom.add(calc, BorderLayout.NORTH);
            bottom.add(new JScrollPane(resultArea), BorderLayout.CENTER);

            frame.add(inputPanel, BorderLayout.CENTER);
            frame.add(bottom, BorderLayout.SOUTH);

            calc.addActionListener(e -> {
                double total = 0;
                boolean failedAnySubject = false;
                try {
                    for (JTextField f : fields) {
                        double m = Double.parseDouble(f.getText().trim());
                        if (m < 0 || m > 100) {
                            JOptionPane.showMessageDialog(frame, "Marks must be between 0 and 100.");
                            return;
                        }
                        if (m < 40) failedAnySubject = true;
                        total += m;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numeric marks.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double percentage = total / subjects.length;
                String grade;
                if (percentage >= 90) grade = "A+";
                else if (percentage >= 80) grade = "A";
                else if (percentage >= 70) grade = "B";
                else if (percentage >= 60) grade = "C";
                else if (percentage >= 40) grade = "D";
                else grade = "F";

                String status = failedAnySubject ? "FAIL" : "PASS";

                resultArea.setText(String.format("Total      : %.0f / %d%nPercentage : %.2f%%%nGrade      : %s%nStatus     : %s",
                        total, subjects.length * 100, percentage, grade, status));
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
