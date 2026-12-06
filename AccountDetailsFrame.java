import javax.swing.*;
import java.awt.*;
public class AccountDetailsFrame extends JFrame {
    public AccountDetailsFrame(Account account) {
        setTitle("Account Details");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel title = new JLabel("MY ACCOUNT DETAILS",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.add(new JLabel("Account Number:"));
        panel.add(new JLabel(account.getAccNo()));
        panel.add(new JLabel("Full Name:"));
        panel.add(new JLabel(account.getName()));
        panel.add(new JLabel("Address:"));
        panel.add(new JLabel(account.getAddress()));
        panel.add(new JLabel("Phone Number:"));
        panel.add(new JLabel(account.getPhoneNo()));
        panel.add(new JLabel("Account Balance:"));
        JLabel balanceLabel = new JLabel("Rs. " + account.getBalance());
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(balanceLabel);
        panel.add(new JLabel("Account Status:"));
        panel.add(new JLabel("Active"));
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
}