import java.awt.*;
import java.awt.event.*;

// Q2. Simple Calculator - AWT (handles division by zero and invalid input)
public class Q02_SimpleCalculatorAWT extends Frame implements ActionListener {

    TextField t1, t2, result;
    Button add, sub, mul, div;

    Q02_SimpleCalculatorAWT() {
        setTitle("Simple Calculator (AWT)");
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 12));
        setSize(380, 250);

        t1 = new TextField(12);
        t2 = new TextField(12);
        result = new TextField(20);
        result.setEditable(false);

        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");

        add(new Label("First Number :"));  add(t1);
        add(new Label("Second Number:"));  add(t2);
        add(add); add(sub); add(mul); add(div);
        add(new Label("Result:"));         add(result);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); System.exit(0); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        double a, b;
        try {
            a = Double.parseDouble(t1.getText().trim());
            b = Double.parseDouble(t2.getText().trim());
        } catch (NumberFormatException ex) {
            result.setText("Invalid input");
            return;
        }

        Object src = e.getSource();
        if (src == add) {
            result.setText(String.valueOf(a + b));
        } else if (src == sub) {
            result.setText(String.valueOf(a - b));
        } else if (src == mul) {
            result.setText(String.valueOf(a * b));
        } else if (src == div) {
            if (b == 0) result.setText("Cannot divide by zero");
            else result.setText(String.valueOf(a / b));
        }
    }

    public static void main(String[] args) {
        new Q02_SimpleCalculatorAWT();
    }
}
