
package transaction;

import java.awt.*;
import javax.swing.*;

public class RecordsPanel extends JPanel {

    private ExpenseManager manager;
    private JTable transactionTable;
    private TransactionTableModel tableModel;

    public RecordsPanel(ExpenseManager manager) {

        this.manager = manager;

        setLayout(new BorderLayout());

        tableModel = new TransactionTableModel(
                manager.getTransactions());

        transactionTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(transactionTable);

        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        updateButton.addActionListener(e -> updateTransaction());

        deleteButton.addActionListener(e -> deleteTransaction());

        refreshButton.addActionListener(e -> refreshTable());
    }

    private void updateTransaction() {

        int row = transactionTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a transaction.");
            return;
        }

        String[] transaction = manager.getTransactions().get(row);

        JTextField typeField = new JTextField(transaction[0]);
        JTextField descriptionField = new JTextField(transaction[1]);
        JTextField amountField = new JTextField(transaction[2]);
        JTextField dateField = new JTextField(transaction[3]);

        Object[] fields = {
            "Type (Income/Expense):", typeField,
            "Description:", descriptionField,
            "Amount:", amountField,
            "Date:", dateField
        };

        int option = JOptionPane.showConfirmDialog(
                this, fields, "Update Transaction",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            if (!ValidationUtil.isTransactionValid(
                    descriptionField.getText(),
                    amountField.getText(),
                    dateField.getText())) {

                JOptionPane.showMessageDialog(this,
                        "Invalid transaction details.");
                return;
            }

            String type = typeField.getText().trim();

            if (!type.equalsIgnoreCase("Income")
                    && !type.equalsIgnoreCase("Expense")) {

                JOptionPane.showMessageDialog(this,
                        "Type must be Income or Expense.");
                return;
            }

            double amount = Double.parseDouble(amountField.getText());

            manager.updateTransaction(
                    row,
                    type,
                    descriptionField.getText(),
                    amount,
                    dateField.getText()
            );

            refreshTable();

            JOptionPane.showMessageDialog(this,
                    "Transaction updated successfully!");
        }
    }

    private void deleteTransaction() {

        int row = transactionTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a transaction.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this transaction?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            manager.deleteTransaction(row);

            refreshTable();

            JOptionPane.showMessageDialog(this,
                    "Transaction deleted successfully!");
        }
    }

    public void refreshTable() {
        tableModel.refreshTable();
    }
}
