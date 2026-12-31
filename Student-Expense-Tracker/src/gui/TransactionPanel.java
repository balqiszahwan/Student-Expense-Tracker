
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TransactionPanel extends JPanel {

    public TransactionPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(Theme.BACKGROUND);

        setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Page title
        JLabel title = new JLabel("Recent Transactions");
        title.setFont(Theme.TITLE_FONT);
        title.setForeground(Theme.DARK_GREEN);

        // Table columns
        String[] columns = {
            "Date", "Description", "Category", "Type", "Amount (RM)"
        };

        // Sample transaction data
        Object[][] data = {
            {"31/12/2026", "Monthly Allowance", "Allowance", "Income", "1000.00"},
            {"30/12/2026", "Lunch", "Food", "Expense", "12.00"},
            {"29/12/2026", "Transport", "Transport", "Expense", "8.00"}
        };

        DefaultTableModel model =
            new DefaultTableModel(data, columns) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(Theme.NORMAL_FONT);
        table.getTableHeader().setFont(Theme.BUTTON_FONT);
        table.getTableHeader().setBackground(Theme.DARK_GREEN);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}
