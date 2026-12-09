import javax.swing.*;
import java.awt.*;

// Q10. Mini Banking GUI Application - Swing
public class Q10_MiniBankingGUISwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Mini Banking Application");
            frame.setSize(420, 380);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(6, 2, 10, 12));

            JTextField accField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField balanceField = new JTextField("0");
            JTextField amountField = new JTextField();

            JButton deposit = new JButton("Deposit");
            JButton withdraw = new JButton("Withdraw");
            JButton check = new JButton("Check Balance");
            JButton clear = new JButton("Clear");

            frame.add(new JLabel("  Account Number:"));  frame.add(accField);
            frame.add(new JLabel("  Customer Name:"));   frame.add(nameField);
            frame.add(new JLabel("  Current Balance:")); frame.add(balanceField);
            frame.add(new JLabel("  Amount:"));          frame.add(amountField);
            frame.add(deposit);                          frame.add(withdraw);
            frame.add(check);                            frame.add(clear);

            // Helper lambdas to read numbers safely (return -1 when invalid)
            java.util.function.Function<JTextField, Double> parse = tf -> {
                try {
                    return Double.parseDouble(tf.getText().trim());
                } catch (NumberFormatException ex) {
                    return -1.0;
                }
            };

            deposit.addActionListener(e -> {
                double bal = parse.apply(balanceField);
                double amt = parse.apply(amountField);
                if (bal < 0 || amt <= 0) {
                    JOptionPane.showMessageDialog(frame, "Enter a valid balance and a positive amount.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                bal += amt;
                balanceField.setText(String.valueOf(bal));
                amountField.setText("");
                JOptionPane.showMessageDialog(frame, "Deposited: " + amt + "\nNew Balance: " + bal);
            });

            withdraw.addActionListener(e -> {
                double bal = parse.apply(balanceField);
                double amt = parse.apply(amountField);
                if (bal < 0 || amt <= 0) {
                    JOptionPane.showMessageDialog(frame, "Enter a valid balance and a positive amount.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                } else if (amt > bal) {
                    JOptionPane.showMessageDialog(frame, "Insufficient balance!",
                            "Transaction Failed", JOptionPane.WARNING_MESSAGE);
                } else {
                    bal -= amt;
                    balanceField.setText(String.valueOf(bal));
                    amountField.setText("");
                    JOptionPane.showMessageDialog(frame, "Withdrawn: " + amt + "\nNew Balance: " + bal);
                }
            });

            check.addActionListener(e -> JOptionPane.showMessageDialog(frame,
                    "Account : " + accField.getText() + "\nName    : " + nameField.getText()
                            + "\nBalance : " + balanceField.getText(),
                    "Balance", JOptionPane.INFORMATION_MESSAGE));

            clear.addActionListener(e -> {
                accField.setText("");
                nameField.setText("");
                balanceField.setText("0");
                amountField.setText("");
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
