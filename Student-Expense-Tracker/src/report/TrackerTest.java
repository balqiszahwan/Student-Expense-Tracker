package report;

import java.util.ArrayList;
import java.util.HashMap;

public class TrackerTest {

    public static void main(String[] args) {

        ArrayList<String[]> transactions = new ArrayList<>();

        // Test income
        transactions.add(new String[] {
                "Income", "Allowance",
                "1000", "2027-01-01"
        });

        transactions.add(new String[] {
                "Income", "Part-time",
                "500", "2027-01-05"
        });

        // Test expenses
        transactions.add(new String[] {
                "Expense", "Food",
                "200", "2027-01-02", "Food"
        });

        transactions.add(new String[] {
                "Expense", "Books",
                "100", "2027-01-10", "Education"
        });

        transactions.add(new String[] {
                "Expense", "Transport",
                "50", "2027-01-15", "Transportation"
        });

        // Test monthly report
        MonthlyReport report = new MonthlyReport(
                transactions, "2027-01");

        System.out.println("===== TEST RESULTS =====");

        System.out.printf("Income: RM %.2f%n",
                report.getTotalIncome());

        System.out.printf("Expenses: RM %.2f%n",
                report.getTotalExpenses());

        System.out.printf("Balance: RM %.2f%n",
                report.getBalance());

        // Test category report
        CategoryReport category = new CategoryReport(transactions);

        System.out.println("\n===== CATEGORY TEST =====");

        HashMap<String, Double> result = category.getCategoryExpenses();

        result.forEach((name, amount) -> System.out.printf(
                "%s: RM %.2f%n",
                name, amount));

        // Verify expected results
        boolean passed = report.getTotalIncome() == 1500 &&
                report.getTotalExpenses() == 350 &&
                report.getBalance() == 1150;

        System.out.println("\n========================");

        if (passed) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("TEST FAILED!");
        }
    }
}