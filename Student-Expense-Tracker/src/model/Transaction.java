package model;

public abstract class Transaction {

    private String description;
    private double amount;
    private String date;
    private Category category;

    public Transaction(String description, double amount, String date) {
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public Transaction(String description, double amount,
                       String date, Category category) {
        this(description, amount, date);
        this.category = category;
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public Category getCategory() {
        return category;
    }

    // Setters
    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Description cannot be empty.");
        }
        this.description = description.trim();
    }

    public void setAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero.");
        }
        this.amount = amount;
    }

    public void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Date cannot be empty.");
        }
        this.date = date.trim();
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // Abstract method for polymorphism
    public abstract String getType();

    // Convert object into MEMBER 3's String[] format
    public String[] toArray() {
        return new String[] {
            getType(),
            description,
            String.valueOf(amount),
            date
        };
    }

    @Override
    public String toString() {
        return getType() + ": " + description
                + " (RM " + amount + ") - " + date;
    }
}