import java.time.LocalDate;
import javax.swing.*;
import java.awt.*;
public class RegisterFrame extends JFrame {
    public RegisterFrame(Bank bank) {
        setTitle("Create New Account");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel(
            "CREATE NEW ACCOUNT",
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 15));

        panel.setBorder(
            BorderFactory.createEmptyBorder(40, 40, 40, 40)
        );

        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField phoneField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField depositField = new JTextField();

        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Address:"));
        panel.add(addressField);

        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(new JLabel("Initial Deposit:"));
        panel.add(depositField);

        JButton createBtn = new JButton("Create Account");

        panel.add(new JLabel(""));
        panel.add(createBtn);

        add(panel, BorderLayout.CENTER);

        createBtn.addActionListener(e -> {

            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String phone = phoneField.getText().trim();

            String password = new String(
                passwordField.getPassword()
            );

            if(name.isEmpty() || address.isEmpty() ||
               phone.isEmpty() || password.isEmpty() ||
               depositField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields!"
                );
                return;
            }

            try {

                double deposit = Double.parseDouble(
                    depositField.getText().trim()
                );

                if(deposit <= 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Initial Deposit must be greater than zero!"
                    );
                    return;
                }

                String accNo = bank.generateAccountNumber();

                Account account = new Account(
                    accNo,
                    name,
                    address,
                    phone,
                    password,
                    deposit
                );

                // Save Account
                bank.createAccount(account);

                // Save Initial Deposit Transaction
                Transaction t = new Transaction(
                    account.getAccNo(),
                    bank.generateTransactionId(),
                    "Initial Deposit",
                    deposit,
                    LocalDate.now().toString(),
                    account.getBalance()
                );

                bank.recordTransaction(t);

                JOptionPane.showMessageDialog(
                    this,
                    "Account Created Successfully!\n\n" +
                    "Your Account Number: " + accNo +
                    "\nInitial Deposit: Rs. " + deposit +
                    "\nPlease remember your Account Number."
                );

                dispose();

            } catch(NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid deposit amount!"
                );
            }
        });

        setVisible(true);
    }
}
