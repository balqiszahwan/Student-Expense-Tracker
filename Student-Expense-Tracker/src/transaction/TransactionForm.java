

package transaction;

import java.awt.*;
import javax.swing.*;

public class TransactionForm extends JPanel {

    private ExpenseManager manager;

    private JComboBox<String> typeCombo;
    private JTextField descriptionField;
    private JTextField amountField;
    private JTextField dateField;

    private RecordsPanel recordsPanel;

    public TransactionForm(ExpenseManager manager,
                           RecordsPanel recordsPanel) {

        this.manager = manager;
        this.recordsPanel = recordsPanel;

        setLayout(new GridLayout(6, 2, 10, 10));

        typeCombo = new JComboBox<>(
                new String[]{"Income", "Expense"});

        descriptionField = new JTextField();
        amountField = new JTextField();
        dateField = new JTextField();

        JButton addButton = new JButton("Add Transaction");
        JButton clearButton = new JButton("Clear");

        add(new JLabel("Transaction Type:"));
        add(typeCombo);

        add(new JLabel("Description:"));
        add(descriptionField);

        add(new JLabel("Amount (RM):"));
        add(amountField);

        add(new JLabel("Date (DD/MM/YYYY):"));
        add(dateField);

        add(addButton);
        add(clearButton);

        addButton.addActionListener(e -> addTransaction());

        clearButton.addActionListener(e -> clearFields());
    }

    private void addTransaction() {

        String type = typeCombo.getSelectedItem().toString();
        String description = descriptionField.getText().trim();
        String amountText = amountField.getText().trim();
        String date = dateField.getText().trim();

        if (!ValidationUtil.isTransactionValid(
                description, amountText, date)) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid transaction details.");
            return;
        }

        double amount = Double.parseDouble(amountText);

        manager.addTransaction(
                type, description, amount, date);

        recordsPanel.refreshTable();

        JOptionPane.showMessageDialog(this,
                "Transaction added successfully!");

        clearFields();
    }

    private void clearFields() {

        typeCombo.setSelectedIndex(0);
        descriptionField.setText("");
        amountField.setText("");
        dateField.setText("");
    }
}
