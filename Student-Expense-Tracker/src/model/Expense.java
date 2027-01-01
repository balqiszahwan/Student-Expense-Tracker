package model;

public class Expense extends Transaction {

    public Expense(String description, double amount, String date) {
        super(description, amount, date);
    }

    public Expense(String description, double amount,
            String date, Category category) {
        super(description, amount, date, category);
    }

    @Override
    public String getType() {
        return "Expense";
    }
}