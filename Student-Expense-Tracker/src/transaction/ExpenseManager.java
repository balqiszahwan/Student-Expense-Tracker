
package transaction;

import java.util.ArrayList;

public class ExpenseManager {

    private ArrayList<String[]> transactions;

    public ExpenseManager() {
        transactions = new ArrayList<>();
    }

    // Add income or expense
    public void addTransaction(String type, String description,
                               double amount, String date) {

        String[] transaction = {
            type,
            description,
            String.valueOf(amount),
            date
        };

        transactions.add(transaction);
    }

    // Display all transactions
    public ArrayList<String[]> getTransactions() {
        return transactions;
    }

    // Search transaction
    public String[] searchTransaction(String description) {

        for (String[] transaction : transactions) {

            if (transaction[1].equalsIgnoreCase(description)) {
                return transaction;
            }
        }

        return null;
    }

    // Update transaction
    public boolean updateTransaction(int index, String type,
                                      String description,
                                      double amount, String date) {

        if (index >= 0 && index < transactions.size()) {

            String[] transaction = {
                type,
                description,
                String.valueOf(amount),
                date
            };

            transactions.set(index, transaction);
            return true;
        }

        return false;
    }

    // Delete transaction
    public boolean deleteTransaction(int index) {

        if (index >= 0 && index < transactions.size()) {

            transactions.remove(index);
            return true;
        }

        return false;
    }
}
