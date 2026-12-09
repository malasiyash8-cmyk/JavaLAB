import javax.swing.*;
import java.awt.*;

// Q5. Course Selection Form - Swing
public class Q05_CourseSelectionFormSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Course Selection Form");
            frame.setSize(420, 400);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(6, 2, 10, 10));

            JTextField nameField = new JTextField();

            JComboBox<String> courseBox = new JComboBox<>(new String[]{"BCA", "BBA", "B.Tech", "MCA", "MBA"});

            JRadioButton male = new JRadioButton("Male");
            JRadioButton female = new JRadioButton("Female");
            JRadioButton other = new JRadioButton("Other");
            ButtonGroup genderGroup = new ButtonGroup();
            genderGroup.add(male);
            genderGroup.add(female);
            genderGroup.add(other);
            JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            genderPanel.add(male); genderPanel.add(female); genderPanel.add(other);

            JCheckBox java = new JCheckBox("Java");
            JCheckBox dbms = new JCheckBox("DBMS");
            JCheckBox cn = new JCheckBox("Networks");
            JCheckBox os = new JCheckBox("OS");
            JPanel subjectPanel = new JPanel(new GridLayout(2, 2));
            subjectPanel.add(java); subjectPanel.add(dbms); subjectPanel.add(cn); subjectPanel.add(os);

            JButton submit = new JButton("Submit");
            JButton reset = new JButton("Reset");

            frame.add(new JLabel("  Student Name:"));   frame.add(nameField);
            frame.add(new JLabel("  Course:"));         frame.add(courseBox);
            frame.add(new JLabel("  Gender:"));         frame.add(genderPanel);
            frame.add(new JLabel("  Subjects:"));       frame.add(subjectPanel);
            frame.add(submit);                          frame.add(reset);

            submit.addActionListener(e -> {
                String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female"
                        : other.isSelected() ? "Other" : "Not selected";

                StringBuilder subjects = new StringBuilder();
                if (java.isSelected()) subjects.append("Java ");
                if (dbms.isSelected()) subjects.append("DBMS ");
                if (cn.isSelected()) subjects.append("Networks ");
                if (os.isSelected()) subjects.append("OS ");
                if (subjects.length() == 0) subjects.append("None");

                String msg = "Name     : " + nameField.getText() + "\n"
                        + "Course   : " + courseBox.getSelectedItem() + "\n"
                        + "Gender   : " + gender + "\n"
                        + "Subjects : " + subjects;
                JOptionPane.showMessageDialog(frame, msg, "Submitted Information",
                        JOptionPane.INFORMATION_MESSAGE);
            });

            reset.addActionListener(e -> {
                nameField.setText("");
                courseBox.setSelectedIndex(0);
                genderGroup.clearSelection();
                java.setSelected(false);
                dbms.setSelected(false);
                cn.setSelected(false);
                os.setSelected(false);
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
