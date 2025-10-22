import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ATM extends JFrame {
    JPasswordField pinField;
    JButton submitButton;
    JButton checkBalance, deposit, withdraw;
    JLabel balanceLabel;
    double balance = 1000;

    public ATM() {
        setTitle("ATM Simulation");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pinField = new JPasswordField(10);
        submitButton = new JButton("Submit");
        checkBalance = new JButton("Check Balance");
        deposit = new JButton("Deposit");
        withdraw = new JButton("Withdraw");
        balanceLabel = new JLabel("Balance: $0");

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String pin = new String(pinField.getPassword());
                if ("1234".equals(pin)) {
                    showATMOptions();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid PIN.");
                }
            }
        });

        checkBalance.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Your Balance: $" + balance);
            }
        });

        deposit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String amount = JOptionPane.showInputDialog("Enter deposit amount:");
                balance += Double.parseDouble(amount);
            }
        });

        withdraw.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String amount = JOptionPane.showInputDialog("Enter withdrawal amount:");
                double withdrawAmount = Double.parseDouble(amount);
                if (withdrawAmount <= balance) {
                    balance -= withdrawAmount;
                } else {
                    JOptionPane.showMessageDialog(null, "Insufficient balance.");
                }
            }
        });

        setLayout(new FlowLayout());
        add(new JLabel("Enter PIN:"));
        add(pinField);
        add(submitButton);

        setVisible(true);
    }

    private void showATMOptions() {
        getContentPane().removeAll();
        add(checkBalance);
        add(deposit);
        add(withdraw);
        add(balanceLabel);
        validate();
        repaint();
    }

    public static void main(String[] args) {
        new ATM();
    }
}
