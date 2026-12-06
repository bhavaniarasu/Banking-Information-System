import javax.swing.*;
import java.awt.*;
public class LoginFrame extends JFrame {
    private Bank bank = new Bank();
    public LoginFrame() {
        setTitle("Banking Information System");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel title = new JLabel("BANKING INFORMATION SYSTEM",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        JLabel accLabel = new JLabel("Account Number:");
        JTextField accField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        JButton createBtn = new JButton("<html><u>Create New Account</u></html>");
        JButton updateBtn = new JButton("<html><u>Update Account</u></html>");
        // Create Account Button Style
        createBtn.setBorderPainted(false);
        createBtn.setContentAreaFilled(false);
        createBtn.setFocusPainted(false);
        createBtn.setForeground(Color.BLUE);
        createBtn.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
        // Update Account Button Style
        updateBtn.setBorderPainted(false);
        updateBtn.setContentAreaFilled(false);
        updateBtn.setFocusPainted(false);
        updateBtn.setForeground(Color.BLUE);
        updateBtn.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
        panel.add(accLabel);
        panel.add(accField);
        panel.add(passLabel);
        panel.add(passField);
        panel.add(new JLabel(""));
        panel.add(loginBtn);
        panel.add(new JLabel(""));
        JPanel linkPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        linkPanel.add(createBtn);
        linkPanel.add(updateBtn);
        panel.add(linkPanel);
        add(panel, BorderLayout.CENTER);
        // Create New Account
        createBtn.addActionListener(e -> {
            new RegisterFrame(bank);
        });

        // Update Account
        updateBtn.addActionListener(e -> {
            String accNo = accField.getText().trim();
            String password = new String(
                passField.getPassword()
            );
            if(accNo.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Enter Account Number and Password!");
                return;
            }
            if(bank.login(accNo, password)) {
                new UpdateAccountFrame(bank, accNo);
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Account Number or Password!");
            }
        });
        // Login Button
        loginBtn.addActionListener(e -> {
            String accNo = accField.getText().trim();
            String password = new String(passField.getPassword());
            if(accNo.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Please enter Account Number and Password!");
                return;
            }
            boolean result = bank.login(accNo, password);
            if(result) {
                JOptionPane.showMessageDialog(this,"Login Successful!");
                Account loggedInAccount =bank.findAccount(accNo);
                new DashboardFrame(bank,loggedInAccount);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Account Number or Password!");
            }
        });
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
