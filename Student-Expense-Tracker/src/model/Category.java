package model;

public final class Category {

    private int categoryId;
    private String categoryName;
    private String description;

    public Category(int categoryId, String categoryName,
            String description) {
        setCategoryId(categoryId);
        setCategoryName(categoryName);
        setDescription(description);
    }

    public Category(String categoryName) {
        this(0, categoryName, "");
    }

    // Getters
    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setCategoryId(int categoryId) {
        if (categoryId < 0) {
            throw new IllegalArgumentException(
                    "Category ID cannot be negative.");
        }
        this.categoryId = categoryId;
    }

    public void setCategoryName(String categoryName) {
        if (categoryName == null ||
                categoryName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Category name cannot be empty.");
        }
        this.categoryName = categoryName.trim();
    }

    public void setDescription(String description) {
        this.description = (description == null)
                ? ""
                : description.trim();
    }

    @Override
    public String toString() {
        return categoryName;
    }
}