package model;

public final class Budget {

    private int budgetId;
    private String budgetName;
    private double budgetLimit;
    private double amountSpent;

    public Budget(int budgetId, String budgetName,
            double budgetLimit) {

        setBudgetId(budgetId);
        setBudgetName(budgetName);
        setBudgetLimit(budgetLimit);
        this.amountSpent = 0.0;
    }

    // Getters
    public int getBudgetId() {
        return budgetId;
    }

    public String getBudgetName() {
        return budgetName;
    }

    public double getBudgetLimit() {
        return budgetLimit;
    }

    public double getAmountSpent() {
        return amountSpent;
    }

    public double getRemainingBudget() {
        return budgetLimit - amountSpent;
    }

    // Setters
    public void setBudgetId(int budgetId) {
        if (budgetId < 0) {
            throw new IllegalArgumentException(
                    "Budget ID cannot be negative.");
        }
        this.budgetId = budgetId;
    }

    public void setBudgetName(String budgetName) {
        if (budgetName == null ||
                budgetName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Budget name cannot be empty.");
        }
        this.budgetName = budgetName.trim();
    }

    public void setBudgetLimit(double budgetLimit) {
        if (!Double.isFinite(budgetLimit) ||
                budgetLimit < 0) {
            throw new IllegalArgumentException(
                    "Budget limit cannot be negative.");
        }
        this.budgetLimit = budgetLimit;
    }

    public void setAmountSpent(double amountSpent) {
        if (!Double.isFinite(amountSpent) ||
                amountSpent < 0) {
            throw new IllegalArgumentException(
                    "Amount spent cannot be negative.");
        }
        this.amountSpent = amountSpent;
    }

    // Add expense to budget
    public void addExpense(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Expense amount must be greater than zero.");
        }
        amountSpent += amount;
    }

    // Check budget status
    public boolean isOverBudget() {
        return amountSpent > budgetLimit;
    }

    @Override
    public String toString() {
        return budgetName
                + " | Limit: RM " + budgetLimit
                + " | Spent: RM " + amountSpent
                + " | Remaining: RM " + getRemainingBudget();
    }
}