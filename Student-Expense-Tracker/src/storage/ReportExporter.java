package storage;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import report.MonthlyReport;
import report.CategoryReport;

public class ReportExporter {

    // Export monthly report
    public static void exportMonthlyReport(
            MonthlyReport report, String filename) {

        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("Monthly Financial Report\n");

            writer.write("Total Income,RM " +
                    String.format("%.2f",
                            report.getTotalIncome())
                    + "\n");

            writer.write("Total Expenses,RM " +
                    String.format("%.2f",
                            report.getTotalExpenses())
                    + "\n");

            writer.write("Balance,RM " +
                    String.format("%.2f",
                            report.getBalance())
                    + "\n");

            System.out.println("Monthly report exported!");

        } catch (IOException e) {

            System.out.println("Export error: " + e.getMessage());
        }
    }

    // Export category report
    public static void exportCategoryReport(
            CategoryReport report, String filename) {

        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("Category,Total Expenses\n");

            HashMap<String, Double> totals = report.getCategoryExpenses();

            for (Map.Entry<String, Double> entry : totals.entrySet()) {

                writer.write(entry.getKey() + "," +
                        String.format("%.2f",
                                entry.getValue())
                        + "\n");
            }

            System.out.println("Category report exported!");

        } catch (IOException e) {

            System.out.println("Export error: " + e.getMessage());
        }
    }
}