package report;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Map;

import transaction.ExpenseManager;
import storage.ReportExporter;

public class ReportsPanel extends JPanel {

    private ExpenseManager manager;

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;

    private JTextField monthField;

    private JTable categoryTable;

    public ReportsPanel(ExpenseManager manager) {

        this.manager = manager;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 248, 246));

        createHeader();
        createSummary();
        createCategoryTable();

        refreshReport();
    }

    // Header
    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(Color.WHITE);
        header.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Financial Reports");

        title.setFont(new Font("Arial",
                Font.BOLD, 24));

        JPanel controls = new JPanel(new FlowLayout());

        controls.setBackground(Color.WHITE);

        monthField = new JTextField(
                YearMonth.now().toString(), 8);

        JButton refreshButton = new JButton("Refresh");

        JButton exportButton = new JButton("Export CSV");

        refreshButton.addActionListener(e -> refreshReport());

        exportButton.addActionListener(e -> exportReport());

        controls.add(new JLabel("Month (YYYY-MM):"));
        controls.add(monthField);
        controls.add(refreshButton);
        controls.add(exportButton);

        header.add(title, BorderLayout.WEST);
        header.add(controls, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    // Summary cards
    private void createSummary() {

        JPanel summary = new JPanel(
                new GridLayout(1, 3, 15, 15));

        summary.setBackground(
                new Color(245, 248, 246));

        incomeLabel = new JLabel("RM 0.00");

        expenseLabel = new JLabel("RM 0.00");

        balanceLabel = new JLabel("RM 0.00");

        summary.add(createCard(
                "Total Income", incomeLabel,
                new Color(220, 245, 225)));

        summary.add(createCard(
                "Total Expenses", expenseLabel,
                new Color(255, 230, 225)));

        summary.add(createCard(
                "Balance", balanceLabel,
                new Color(225, 235, 250)));

        add(summary, BorderLayout.CENTER);
    }

    private JPanel createCard(
            String title, JLabel value, Color color) {

        JPanel card = new JPanel(
                new GridLayout(2, 1, 5, 5));

        card.setBackground(color);

        card.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15));

        JLabel heading = new JLabel(title);

        heading.setFont(new Font("Arial",
                Font.BOLD, 15));

        value.setFont(new Font("Arial",
                Font.BOLD, 22));

        card.add(heading);
        card.add(value);

        return card;
    }

    // Category table
    private void createCategoryTable() {

        JPanel bottom = new JPanel(new BorderLayout());

        bottom.setBackground(Color.WHITE);

        JLabel title = new JLabel("Expense by Category");

        title.setFont(new Font("Arial",
                Font.BOLD, 18));

        String[] columns = {
                "Category", "Total Expenses"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        categoryTable = new JTable(model);

        categoryTable.setRowHeight(28);

        bottom.add(title, BorderLayout.NORTH);

        bottom.add(new JScrollPane(categoryTable),
                BorderLayout.CENTER);

        bottom.setPreferredSize(new Dimension(0, 220));

        add(bottom, BorderLayout.SOUTH);
    }

    // Refresh report
    public void refreshReport() {

        try {

            String month = monthField.getText().trim();

            YearMonth.parse(month);

            MonthlyReport monthly = new MonthlyReport(
                    manager.getTransactions(), month);

            incomeLabel.setText(String.format(
                    "RM %.2f", monthly.getTotalIncome()));

            expenseLabel.setText(String.format(
                    "RM %.2f", monthly.getTotalExpenses()));

            balanceLabel.setText(String.format(
                    "RM %.2f", monthly.getBalance()));

            CategoryReport category = new CategoryReport(
                    getMonthlyTransactions(month));

            DefaultTableModel model = (DefaultTableModel) categoryTable.getModel();

            model.setRowCount(0);

            for (Map.Entry<String, Double> entry : category.getCategoryExpenses().entrySet()) {

                model.addRow(new Object[] {
                        entry.getKey(),
                        String.format("RM %.2f",
                                entry.getValue())
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid month (YYYY-MM).",
                    "Invalid Month",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Filter transactions by month
    private ArrayList<String[]> getMonthlyTransactions(
            String month) {

        ArrayList<String[]> result = new ArrayList<>();

        for (String[] t : manager.getTransactions()) {

            if (t.length >= 4 &&
                    t[3].startsWith(month)) {

                result.add(t);
            }
        }

        return result;
    }

    // Export report
    private void exportReport() {

        try {

            String month = monthField.getText().trim();

            YearMonth.parse(month);

            String filename = "MonthlyReport_" + month + ".csv";

            MonthlyReport monthly = new MonthlyReport(
                    manager.getTransactions(), month);

            ReportExporter.exportMonthlyReport(
                    monthly, filename);

            JOptionPane.showMessageDialog(
                    this,
                    "Report exported successfully!\n"
                            + filename);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to export report.",
                    "Export Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}