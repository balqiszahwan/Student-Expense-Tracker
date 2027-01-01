package report;

import java.util.ArrayList;

public class MonthlyReport {

    private ArrayList<String[]> transactions;

    private String selectedMonth;

    public MonthlyReport(
            ArrayList<String[]> transactions,
            String selectedMonth) {

        this.transactions = transactions;
        this.selectedMonth = selectedMonth;
    }

    // Calculate total income
    public double getTotalIncome() {

        double total = 0;

        for (String[] t : transactions) {

            if (t.length >= 4 &&
                    t[0].equalsIgnoreCase("Income") &&
                    t[3].startsWith(selectedMonth)) {

                try {
                    total += Double.parseDouble(t[2]);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid income amount");
                }
            }
        }

        return total;
    }

    // Calculate total expenses
    public double getTotalExpenses() {

        double total = 0;

        for (String[] t : transactions) {

            if (t.length >= 4 &&
                    t[0].equalsIgnoreCase("Expense") &&
                    t[3].startsWith(selectedMonth)) {

                try {
                    total += Double.parseDouble(t[2]);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid expense amount");
                }
            }
        }

        return total;
    }

    // Calculate balance
    public double getBalance() {

        return getTotalIncome() - getTotalExpenses();
    }

    // Display report
    public void displayReport() {

        System.out.println("\n===== MONTHLY REPORT =====");

        System.out.println("Month: " + selectedMonth);

        System.out.printf("Total Income: RM %.2f%n",
                getTotalIncome());

        System.out.printf("Total Expenses: RM %.2f%n",
                getTotalExpenses());

        System.out.printf("Balance: RM %.2f%n",
                getBalance());
    }
}