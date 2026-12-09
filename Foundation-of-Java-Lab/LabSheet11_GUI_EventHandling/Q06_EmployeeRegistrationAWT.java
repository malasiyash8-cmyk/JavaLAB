import java.awt.*;
import java.awt.event.*;

// Q6. Employee Registration Form - AWT
public class Q06_EmployeeRegistrationAWT extends Frame implements ActionListener {

    TextField tId, tName, tDesignation, tSalary;
    Choice department;
    CheckboxGroup genderGroup;
    Checkbox male, female, other;
    Button submit, clear;
    TextArea output;

    Q06_EmployeeRegistrationAWT() {
        setTitle("Employee Registration Form (AWT)");
        setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        setSize(440, 520);

        tId = new TextField(22);
        tName = new TextField(22);
        tDesignation = new TextField(22);
        tSalary = new TextField(22);

        department = new Choice();
        department.add("Computer Science");
        department.add("Human Resources");
        department.add("Finance");
        department.add("Marketing");
        department.add("Operations");

        genderGroup = new CheckboxGroup();
        male = new Checkbox("Male", genderGroup, false);
        female = new Checkbox("Female", genderGroup, false);
        other = new Checkbox("Other", genderGroup, false);

        submit = new Button("Submit");
        clear = new Button("Clear");
        output = new TextArea(7, 45);
        output.setEditable(false);

        add(new Label("Employee ID :"));   add(tId);
        add(new Label("Name        :"));   add(tName);
        add(new Label("Department  :"));   add(department);
        add(new Label("Designation :"));   add(tDesignation);
        add(new Label("Salary      :"));   add(tSalary);
        add(new Label("Gender      :"));   add(male); add(female); add(other);
        add(submit); add(clear);
        add(output);

        submit.addActionListener(this);
        clear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); System.exit(0); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            Checkbox sel = genderGroup.getSelectedCheckbox();
            String gender = (sel == null) ? "Not selected" : sel.getLabel();
            output.setText("Employee ID : " + tId.getText() + "\n"
                    + "Name        : " + tName.getText() + "\n"
                    + "Department  : " + department.getSelectedItem() + "\n"
                    + "Designation : " + tDesignation.getText() + "\n"
                    + "Salary      : " + tSalary.getText() + "\n"
                    + "Gender      : " + gender);
        } else if (e.getSource() == clear) {
            tId.setText("");
            tName.setText("");
            tDesignation.setText("");
            tSalary.setText("");
            department.select(0);
            genderGroup.setSelectedCheckbox(null);
            output.setText("");
        }
    }

    public static void main(String[] args) {
        new Q06_EmployeeRegistrationAWT();
    }
}
