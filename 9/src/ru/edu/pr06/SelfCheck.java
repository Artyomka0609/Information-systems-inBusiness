package ru.edu.pr06;

import java.nio.file.*;
import java.util.*;

public class SelfCheck {
    private static void rejected(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException ex) { return; }
        throw new AssertionError("Expected an error");
    }
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }
    public static void main(String[] args) throws Exception {
        Warehouse w = new Warehouse();
        w.addItem(new StockItem("A", "SSD", Category.parse("45"), 2));
        w.receive("A", 3);
        check(w.totalsByCategory().get(Category.STORAGE) == 5);
        w.issue("A", 5);
        rejected(() -> w.issue("A", 1));
        rejected(() -> w.receive("A", 0));
        rejected(() -> w.issue("B", 1));
        rejected(() -> new StockItem("", "SSD", Category.STORAGE, 0));
        rejected(() -> Category.parse("UNKNOWN"));
        rejected(() -> w.addItem(new StockItem("A", "SSD", Category.STORAGE, 1)));
        List<StockItem> found = w.findByCategory(Category.STORAGE);
        found.get(0).increase(8);
        found.clear();
        check(w.totalsByCategory().get(Category.STORAGE) == 0);
        check(w.movements().size() == 2 && w.categories().size() == 1);
        Warehouse imported = new Warehouse();
        Path file = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);
        for (String line : Files.readAllLines(file).stream().skip(1).toList()) {
            String[] f = line.split(";", -1);
            if (f.length != 4) throw new IllegalArgumentException("Expected 4 fields");
            imported.addItem(new StockItem(f[0], f[1], Category.parse(f[2]),
                    Integer.parseInt(f[3])));
        }
        System.out.println(imported.totalsByCategory());
        System.out.println("PASS");
    }
}