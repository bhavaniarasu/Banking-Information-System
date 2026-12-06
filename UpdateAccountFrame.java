import javax.swing.*;
import java.awt.*;
public class UpdateAccountFrame extends JFrame {
    public UpdateAccountFrame(Bank bank, String accNo) {
        setTitle("Update Account Details");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 15));
        JLabel title = new JLabel("UPDATE ACCOUNT DETAILS");
        JLabel nameLabel = new JLabel("Name:");
        JLabel addressLabel = new JLabel("Address:");
        JLabel phoneLabel = new JLabel("Phone Number:");
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField phoneField = new JTextField();
        JButton updateButton = new JButton("Update");
        JButton cancelButton = new JButton("Cancel");
        add(title);
        add(new JLabel(""));
        add(nameLabel);
        add(nameField);

        add(addressLabel);
        add(addressField);

        add(phoneLabel);
        add(phoneField);

        add(updateButton);
        add(cancelButton);

        updateButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String phone = phoneField.getText().trim();
            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please fill all fields!"
                );
                return;
            }
            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "Enter a valid 10-digit phone number!");
                return;
            }
            bank.updateName(accNo, name);
            bank.updateAddress(accNo, address);
            bank.updatePhoneNumber(accNo, phone);
            JOptionPane.showMessageDialog(this, "Account Details Updated Successfully!");

            dispose();
        });
        cancelButton.addActionListener(e -> dispose());
        setVisible(true);
    }
}
