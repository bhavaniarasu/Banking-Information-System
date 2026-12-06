import javax.swing.*;
import java.awt.*;
public class FundTransferFrame extends JFrame {
    public FundTransferFrame(Bank bank, Account account) {
        setTitle("Fund Transfer");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel title = new JLabel("FUND TRANSFER",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        JLabel senderLabel = new JLabel("Your Account Number:");
        JTextField senderField = new JTextField(account.getAccNo());
        senderField.setEditable(false);
        JLabel receiverLabel = new JLabel("Receiver Account Number:");
        JTextField receiverField = new JTextField();
        JLabel amountLabel = new JLabel("Transfer Amount:");
        JTextField amountField = new JTextField();
        JButton transferBtn = new JButton("Transfer");
        panel.add(senderLabel);
        panel.add(senderField);

        panel.add(receiverLabel);
        panel.add(receiverField);

        panel.add(amountLabel);
        panel.add(amountField);

        panel.add(new JLabel(""));
        panel.add(transferBtn);
        add(panel, BorderLayout.CENTER);
        transferBtn.addActionListener(e -> {
            String receiverAccNo =receiverField.getText().trim();
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if(receiverAccNo.isEmpty() || amount <= 0) {
                    JOptionPane.showMessageDialog(this,"Please enter valid details!");
                    return;
                }
                if(receiverAccNo.equals(account.getAccNo())) {
                    JOptionPane.showMessageDialog(this,"You cannot transfer money to your own account!");
                    return;
                }
                if(amount > account.getBalance()) {
                    JOptionPane.showMessageDialog(this,"Insufficient Balance!");
                    return;
                }
                Account receiver =bank.findAccount(receiverAccNo);
                if(receiver == null) {
                    JOptionPane.showMessageDialog(this,"Receiver Account Not Found!");
                    return;
                }
                bank.transferFunds(account.getAccNo(),receiverAccNo,amount);
                JOptionPane.showMessageDialog(this,"Fund Transfer Successful!\n" +"Receiver: " + receiverAccNo +"\nAmount: " + amount +"\nRemaining Balance: " +account.getBalance());
                receiverField.setText("");
                amountField.setText("");
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Please enter a valid amount!");
            }
        });
        setVisible(true);
    }
}