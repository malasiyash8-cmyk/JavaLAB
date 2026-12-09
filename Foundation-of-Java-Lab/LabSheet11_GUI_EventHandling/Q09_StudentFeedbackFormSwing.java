import javax.swing.*;
import java.awt.*;

// Q9. Student Feedback Form - Swing
public class Q09_StudentFeedbackFormSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Student Feedback Form");
            frame.setSize(480, 560);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(8, 2, 10, 10));

            JTextField nameField = new JTextField();
            JTextField rollField = new JTextField();
            JTextField courseField = new JTextField();

            String[] ratings = {"Excellent", "Very Good", "Good", "Average", "Poor"};
            JRadioButton[] ratingButtons = new JRadioButton[ratings.length];
            ButtonGroup ratingGroup = new ButtonGroup();
            JPanel ratingPanel = new JPanel(new GridLayout(ratings.length, 1));
            for (int i = 0; i < ratings.length; i++) {
                ratingButtons[i] = new JRadioButton(ratings[i]);
                ratingGroup.add(ratingButtons[i]);
                ratingPanel.add(ratingButtons[i]);
            }

            String[] aspects = {"Teaching", "Laboratory", "Course Material", "Assignments"};
            JCheckBox[] aspectBoxes = new JCheckBox[aspects.length];
            JPanel aspectPanel = new JPanel(new GridLayout(aspects.length, 1));
            for (int i = 0; i < aspects.length; i++) {
                aspectBoxes[i] = new JCheckBox(aspects[i]);
                aspectPanel.add(aspectBoxes[i]);
            }

            JTextArea comments = new JTextArea(3, 20);
            comments.setLineWrap(true);

            JButton submit = new JButton("Submit");
            JButton reset = new JButton("Reset");

            frame.add(new JLabel("  Student Name:"));   frame.add(nameField);
            frame.add(new JLabel("  Roll Number:"));    frame.add(rollField);
            frame.add(new JLabel("  Course:"));         frame.add(courseField);
            frame.add(new JLabel("  Rating:"));         frame.add(ratingPanel);
            frame.add(new JLabel("  Feedback on:"));    frame.add(aspectPanel);
            frame.add(new JLabel("  Comments:"));       frame.add(new JScrollPane(comments));
            frame.add(submit);                          frame.add(reset);

            submit.addActionListener(e -> {
                String rating = "Not selected";
                for (JRadioButton rb : ratingButtons) {
                    if (rb.isSelected()) rating = rb.getText();
                }
                StringBuilder selected = new StringBuilder();
                for (JCheckBox cb : aspectBoxes) {
                    if (cb.isSelected()) selected.append(cb.getText()).append(", ");
                }
                String aspectText = selected.length() == 0 ? "None"
                        : selected.substring(0, selected.length() - 2);

                String msg = "Name     : " + nameField.getText() + "\n"
                        + "Roll No  : " + rollField.getText() + "\n"
                        + "Course   : " + courseField.getText() + "\n"
                        + "Rating   : " + rating + "\n"
                        + "Feedback : " + aspectText + "\n"
                        + "Comments : " + comments.getText();
                JOptionPane.showMessageDialog(frame, msg, "Feedback Submitted",
                        JOptionPane.INFORMATION_MESSAGE);
            });

            reset.addActionListener(e -> {
                nameField.setText("");
                rollField.setText("");
                courseField.setText("");
                ratingGroup.clearSelection();
                for (JCheckBox cb : aspectBoxes) cb.setSelected(false);
                comments.setText("");
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
