import javax.swing.*;
import java.awt.*;
public class WithdrawFrame extends JFrame {
    public WithdrawFrame(Bank bank, Account account) {
        setTitle("Withdraw Money");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel title = new JLabel("WITHDRAW MONEY",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        JLabel accLabel = new JLabel("Account Number:");
        JTextField accField = new JTextField(account.getAccNo());
        accField.setEditable(false);
        JLabel amountLabel = new JLabel("Enter Amount:");

        JTextField amountField = new JTextField();

        JButton withdrawBtn = new JButton("Withdraw");

        panel.add(accLabel);
        panel.add(accField);

        panel.add(amountLabel);
        panel.add(amountField);

        panel.add(new JLabel(""));
        panel.add(withdrawBtn);

        add(panel, BorderLayout.CENTER);

        withdrawBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(
                    amountField.getText().trim()
                );

                if(amount <= 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid amount!"
                    );

                    return;
                }

                if(amount > account.getBalance()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Insufficient Balance!"
                    );

                    return;
                }

                bank.withdraw(account.getAccNo(), amount);

                JOptionPane.showMessageDialog(
                    this,
                    "Amount Withdrawn Successfully!\n" +
                    "Remaining Balance: " + account.getBalance()
                );

                amountField.setText("");

            } catch(NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount!"
                );
            }
        });

        setVisible(true);
    }
}
