package ru.edu.pr11;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class BonusCalculator {
    private static final double KPI_THRESHOLD = 80.0;
    private final BonusPolicy policy;

    public BonusCalculator() {
        this(BonusPolicy.STANDARD);
    }

    public BonusCalculator(BonusPolicy policy) {
        this.policy = Objects.requireNonNull(policy);
    }

    public double calculate(EmployeePerformance p) {
        if (p == null) {
            throw new IllegalArgumentException("Не указаны данные сотрудника");
        }
        // Ставки в целых процентах исключают ошибки при сложении дробей.
        int rate = p.kpiPercent() >= KPI_THRESHOLD ? 15 : 5;
        if (p.rating() == 5) rate += 5;
        if (p.years() > 5) rate += 2;

        BigDecimal base = BigDecimal.valueOf(p.salary()).multiply(BigDecimal.valueOf(rate, 2));
        return policy.apply(base).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
