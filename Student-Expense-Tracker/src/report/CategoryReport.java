package report;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CategoryReport {

    private ArrayList<String[]> transactions;

    public CategoryReport(ArrayList<String[]> transactions) {

        this.transactions = transactions;
    }

    // Calculate expenses by category
    public HashMap<String, Double> getCategoryExpenses() {

        HashMap<String, Double> categoryTotals = new HashMap<>();

        for (String[] t : transactions) {

            if (t.length >= 4 &&
                    t[0].equalsIgnoreCase("Expense")) {

                try {

                    double amount = Double.parseDouble(t[2]);

                    String category = "Uncategorized";

                    if (t.length >= 5 &&
                            !t[4].trim().isEmpty()) {

                        category = t[4];
                    }

                    categoryTotals.put(
                            category,
                            categoryTotals.getOrDefault(
                                    category, 0.0) + amount);

                } catch (NumberFormatException e) {

                    System.out.println("Invalid amount");
                }
            }
        }

        return categoryTotals;
    }

    // Display category report
    public void displayReport() {

        System.out.println("\n===== CATEGORY REPORT =====");

        HashMap<String, Double> totals = getCategoryExpenses();

        for (Map.Entry<String, Double> entry : totals.entrySet()) {

            System.out.printf("%s: RM %.2f%n",
                    entry.getKey(),
                    entry.getValue());
        }
    }
}