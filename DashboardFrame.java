import javax.swing.*;
import java.awt.*;
public class DashboardFrame extends JFrame {
    public DashboardFrame(Bank bank, Account account) {
        setTitle("Banking Information System - Dashboard");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        JLabel title = new JLabel("BANKING DASHBOARD",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);
        JLabel welcome = new JLabel("Welcome, " + account.getName(),JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(welcome, BorderLayout.NORTH);
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton detailsBtn = new JButton("Account Details");
        JButton historyBtn = new JButton("Transaction History");
        JButton transferBtn = new JButton("Fund Transfer");
        JButton logoutBtn = new JButton("Logout");

        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(detailsBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(transferBtn);
        buttonPanel.add(logoutBtn);

        centerPanel.add(buttonPanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
        depositBtn.addActionListener(e -> {
        new DepositFrame(bank, account);
        });
        withdrawBtn.addActionListener(e -> {
            new WithdrawFrame(bank, account);
        });
        detailsBtn.addActionListener(e -> {
            new AccountDetailsFrame(account);
        });
        historyBtn.addActionListener(e -> {
            new TransactionHistoryFrame(bank,account);
        });
        transferBtn.addActionListener(e -> {
            new FundTransferFrame(bank, account);
        });
        logoutBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,"Are you sure you want to logout?","Logout",JOptionPane.YES_NO_OPTION);
            if(choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame();
            }});
        setVisible(true);
    }
}
