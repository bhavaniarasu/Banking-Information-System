import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class TransactionHistoryFrame extends JFrame {
    public TransactionHistoryFrame(Bank bank, Account account) {
        setTitle("Transaction History");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel title = new JLabel("TRANSACTION HISTORY",JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);
        String[] columns = {"Transaction ID","Type","Amount","Date","Balance"};
        DefaultTableModel model =new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        List<Transaction> history = bank.getTransactionHistory(account.getAccNo());
        for(Transaction t : history) {
            model.addRow(new Object[] {
                t.getId(),
                t.getType(),
                t.getAmount(),
                t.getDate(),
                t.getBalance()
            });
        }
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        if(history.isEmpty()) {
            JOptionPane.showMessageDialog(this,"No Transactions Found!" );
        }
        setVisible(true);
    }
}
