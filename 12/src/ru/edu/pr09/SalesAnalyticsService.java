package ru.edu.pr09;

import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalyticsService {
    private static final int PREFIX_LENGTH = 45;
    private static String managerKey(Sale sale) {
        String name = sale.manager();
        int length = Math.min(PREFIX_LENGTH, name.codePointCount(0, name.length()));
        return name.substring(0, name.offsetByCodePoints(0, length));
    }

    private static final Comparator<Sale> ORDER = Comparator
            .comparingDouble(Sale::amount).reversed()
            .thenComparing(SalesAnalyticsService::managerKey);

    public List<Sale> topSales(List<Sale> sales, double min, int limit) {
        if (!Double.isFinite(min) || min < 0 || limit < 0)
            throw new IllegalArgumentException("Проверьте порог и размер выборки");
        return sales.stream()
                .filter(sale -> sale.amount() >= min)
                .sorted(ORDER)
                .limit(limit)
                .toList();
    }

    public Optional<Sale> maxSale(List<Sale> sales) {
        return sales.stream().min(ORDER);
    }

    public Map<String, Double> totalsByManager(List<Sale> sales) {
        return sales.stream().collect(Collectors.groupingBy(Sale::manager,
                Collectors.summingDouble(Sale::amount)));
    }

    public double averageByRegion(List<Sale> sales, String region) {
        if (region == null || region.isBlank())
            throw new IllegalArgumentException("Укажите регион");
        return sales.stream().filter(s -> region.equals(s.region()))
                .mapToDouble(Sale::amount).average().orElse(0);
    }
}