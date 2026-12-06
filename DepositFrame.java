import javax.swing.*;
import java.awt.*;
public class DepositFrame extends JFrame {
    public DepositFrame(Bank bank, Account account) {
        setTitle("Deposit Money");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel title = new JLabel("DEPOSIT MONEY",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        JLabel accLabel = new JLabel("Account Number:");
        JTextField accField = new JTextField(account.getAccNo());
        accField.setEditable(false);
        JLabel amountLabel = new JLabel("Enter Amount:");
        JTextField amountField = new JTextField();
        JButton depositBtn = new JButton("Deposit");
        panel.add(accLabel);
        panel.add(accField);

        panel.add(amountLabel);
        panel.add(amountField);

        panel.add(new JLabel(""));
        panel.add(depositBtn);

        add(panel, BorderLayout.CENTER);
        depositBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if(amount <= 0) {
                    JOptionPane.showMessageDialog(this,"Enter a valid amount!");
                    return;
                }
                bank.deposit(account.getAccNo(), amount);
                JOptionPane.showMessageDialog(this,"Amount Deposited Successfully!");
                amountField.setText("");
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Please enter a valid amount!");
            }
        });
        setVisible(true);
    }
}
