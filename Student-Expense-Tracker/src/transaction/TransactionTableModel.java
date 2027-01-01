
package transaction;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class TransactionTableModel extends AbstractTableModel {

    private String[] columnNames = {
        "Type", "Description", "Amount (RM)", "Date"
    };

    private ArrayList<String[]> transactions;

    public TransactionTableModel(ArrayList<String[]> transactions) {
        this.transactions = transactions;
    }

    @Override
    public int getRowCount() {
        return transactions.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        return transactions.get(row)[column];
    }

    // Refresh table after changes
    public void refreshTable() {
        fireTableDataChanged();
    }
}
