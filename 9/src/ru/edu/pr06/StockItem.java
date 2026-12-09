package ru.edu.pr06;

public class StockItem {
    private final String code;
    private final String name;
    private final Category category;
    private int quantity;

    public StockItem(String code, String name, Category category, int quantity) {
        if (code == null || code.isBlank() || name == null || name.isBlank()
                || category == null || quantity < 0)
            throw new IllegalArgumentException("Invalid stock item");
        this.code = code.strip();
        this.name = name.strip();
        this.category = category;
        this.quantity = quantity;
    }

    public void increase(int q) {
        if (q <= 0) throw new IllegalArgumentException("Invalid quantity");
        quantity = Math.addExact(quantity, q);
    }

    public void decrease(int q) {
        if (q <= 0 || q > quantity)
            throw new IllegalArgumentException("Invalid issue quantity");
        quantity -= q;
    }

    StockItem copy() { return new StockItem(code, name, category, quantity); }
    public String getCode() { return code; }
    public Category getCategory() { return category; }
    public int getQuantity() { return quantity; }

    @Override public boolean equals(Object other) {
        return other instanceof StockItem item && code.equals(item.code);
    }
    @Override public int hashCode() { return code.hashCode(); }
}