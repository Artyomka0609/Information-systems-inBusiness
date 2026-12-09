package ru.edu.pr09;

import java.nio.file.*;
import java.util.*;

public class SelfCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }
    private static void rejected(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException ex) { return; }
        throw new AssertionError("Expected an error");
    }
    public static void main(String[] args) throws Exception {
        SalesAnalyticsService service = new SalesAnalyticsService();
        String prefix = "A".repeat(45);
        Sale first = new Sale("S1", prefix + "Z", "M", 100);
        Sale second = new Sale("S2", prefix + "A", "M", 100);
        Sale third = new Sale("S3", "Z", "T", 100);
        Sale fourth = new Sale("S4", "Z", "T", 99);
        List<Sale> sales = new ArrayList<>(List.of(third, first, second, fourth));
        List<Sale> original = List.copyOf(sales);
        check(service.topSales(sales, 100, 4).equals(List.of(first, second, third)));
        check(service.topSales(sales, 100, 1).equals(List.of(first)));
        check(service.topSales(sales, 0, 0).isEmpty());
        check(service.maxSale(List.of()).isEmpty());
        check(service.maxSale(sales).orElseThrow().equals(first));
        check(service.totalsByManager(sales).get("Z") == 199);
        check(service.averageByRegion(sales, "T") == 99.5);
        check(service.averageByRegion(sales, "X") == 0);
        check(original.equals(sales));
        rejected(() -> service.topSales(sales, 0, -1));
        rejected(() -> new Sale("", "Z", "M", 0));
        rejected(() -> new Sale("S", "Z", "M", Double.NaN));
        List<Sale> imported = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of(args.length == 0
                ? "data/sample.csv" : args[0])).stream().skip(1).toList()) {
            String[] f = line.split(";", -1);
            if (f.length != 4) throw new IllegalArgumentException("Expected 4 fields");
            imported.add(new Sale(f[0], f[1], f[2], Double.parseDouble(f[3])));
        }
        System.out.println(service.maxSale(imported));
        System.out.println(service.totalsByManager(imported));
        System.out.println("PASS");
    }
}