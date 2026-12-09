package ru.edu.pr06;

import java.util.*;

public class Warehouse {
    private final Map<String, StockItem> items = new HashMap<>();
    private final List<StockMovement> movements = new ArrayList<>();

    public void addItem(StockItem item) {
        if (item == null || items.putIfAbsent(item.getCode(), item.copy()) != null)
            throw new IllegalArgumentException("Missing item or duplicate code");
    }

    private StockItem find(String code) {
        StockItem item = items.get(code);
        if (item == null) throw new IllegalArgumentException("Unknown code");
        return item;
    }

    public void receive(String code, int q) {
        find(code).increase(q);
        movements.add(new StockMovement(code, MovementType.RECEIVE, q));
    }

    public void issue(String code, int q) {
        find(code).decrease(q);
        movements.add(new StockMovement(code, MovementType.ISSUE, q));
    }

    public List<StockItem> findByCategory(Category category) {
        List<StockItem> result = new ArrayList<>();
        for (StockItem item : items.values())
            if (item.getCategory() == category) result.add(item.copy());
        return result;
    }

    public Set<Category> categories() {
        Set<Category> result = EnumSet.noneOf(Category.class);
        for (StockItem item : items.values()) result.add(item.getCategory());
        return result;
    }

    public Map<Category, Integer> totalsByCategory() {
        Map<Category, Integer> totals = new EnumMap<>(Category.class);
        for (StockItem item : items.values())
            totals.merge(item.getCategory(), item.getQuantity(), Math::addExact);
        return totals;
    }

    public List<StockMovement> movements() { return List.copyOf(movements); }
}