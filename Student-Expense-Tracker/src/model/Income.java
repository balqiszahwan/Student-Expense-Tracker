package model;

public class Income extends Transaction {

    public Income(String description, double amount, String date) {
        super(description, amount, date);
    }

    public Income(String description, double amount,
            String date, Category category) {
        super(description, amount, date, category);
    }

    @Override
    public String getType() {
        return "Income";
    }
}