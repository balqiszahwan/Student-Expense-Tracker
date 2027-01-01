
package transaction;

import java.awt.*;
import javax.swing.*;

public class SearchPanel extends JPanel {

    private JTextField searchField;
    private JButton searchButton;
    private JButton resetButton;
    private ExpenseManager manager;

    public SearchPanel(ExpenseManager manager) {

        this.manager = manager;

        setLayout(new FlowLayout(FlowLayout.LEFT));

        searchField = new JTextField(15);
        searchButton = new JButton("Search");
        resetButton = new JButton("Reset");

        add(new JLabel("Search Transaction:"));
        add(searchField);
        add(searchButton);
        add(resetButton);

        searchButton.addActionListener(e -> searchTransaction());

        resetButton.addActionListener(e -> searchField.setText(""));
    }

    private void searchTransaction() {

        String description = searchField.getText().trim();

        if (description.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a description.");
            return;
        }

        String[] result = manager.searchTransaction(description);

        if (result != null) {

            JOptionPane.showMessageDialog(this,
                    "Transaction Found!\n"
                    + "Type: " + result[0] + "\n"
                    + "Description: " + result[1] + "\n"
                    + "Amount: RM " + result[2] + "\n"
                    + "Date: " + result[3]);

        } else {

            JOptionPane.showMessageDialog(this,
                    "Transaction not found.");
        }
    }
}
