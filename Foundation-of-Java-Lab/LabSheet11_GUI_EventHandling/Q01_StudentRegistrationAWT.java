import java.awt.*;
import java.awt.event.*;

// Q1. Student Registration Form - AWT
public class Q01_StudentRegistrationAWT extends Frame implements ActionListener {

    Label lName, lRoll, lCourse, lGender, lSem, lOutput;
    TextField tName, tRoll, tCourse;
    Checkbox male, female, other;
    CheckboxGroup genderGroup;
    Choice semester;
    Button submit, reset;
    TextArea output;

    Q01_StudentRegistrationAWT() {
        setTitle("Student Registration Form (AWT)");
        setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        setSize(420, 520);

        lName = new Label("Student Name :");
        tName = new TextField(22);
        lRoll = new Label("Roll Number  :");
        tRoll = new TextField(22);
        lCourse = new Label("Course       :");
        tCourse = new TextField(22);

        lGender = new Label("Gender       :");
        genderGroup = new CheckboxGroup();      // only one gender can be selected
        male = new Checkbox("Male", genderGroup, false);
        female = new Checkbox("Female", genderGroup, false);
        other = new Checkbox("Other", genderGroup, false);

        lSem = new Label("Semester     :");
        semester = new Choice();
        for (int i = 1; i <= 8; i++) semester.add("Semester " + i);

        submit = new Button("Submit");
        reset = new Button("Reset");
        output = new TextArea(6, 40);
        output.setEditable(false);

        add(lName); add(tName);
        add(lRoll); add(tRoll);
        add(lCourse); add(tCourse);
        add(lGender); add(male); add(female); add(other);
        add(lSem); add(semester);
        add(submit); add(reset);
        add(output);

        submit.addActionListener(this);
        reset.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); System.exit(0); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            Checkbox sel = genderGroup.getSelectedCheckbox();
            String gender = (sel == null) ? "Not selected" : sel.getLabel();
            output.setText("Name     : " + tName.getText() + "\n"
                    + "Roll No  : " + tRoll.getText() + "\n"
                    + "Course   : " + tCourse.getText() + "\n"
                    + "Gender   : " + gender + "\n"
                    + "Semester : " + semester.getSelectedItem());
        } else if (e.getSource() == reset) {
            tName.setText("");
            tRoll.setText("");
            tCourse.setText("");
            genderGroup.setSelectedCheckbox(null);
            semester.select(0);
            output.setText("");
        }
    }

    public static void main(String[] args) {
        new Q01_StudentRegistrationAWT();
    }
}
