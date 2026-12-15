package ru.edu.pr11;

public final class SelfCheck {
    private static int passed;

    public static void main(String[] args) {
        passed = 0;
        var calc = new BonusCalculator(BonusPolicy.VARIANT_8);
        check("KPI 79,99 → 7250", calc.calculate(new EmployeePerformance(100000, 79.99, 4, 2)) == 7250);
        check("KPI 80 → 21750", calc.calculate(new EmployeePerformance(100000, 80, 4, 2)) == 21750);
        check("Стаж 5 лет → 21750", calc.calculate(new EmployeePerformance(100000, 80, 4, 5)) == 21750);
        check("Стаж 6 лет → 24650", calc.calculate(new EmployeePerformance(100000, 80, 4, 6)) == 24650);
        check("Рейтинг 5 и стаж 6 лет → 31900", calc.calculate(new EmployeePerformance(100000, 100, 5, 6)) == 31900);
        check("Нулевой оклад", calc.calculate(new EmployeePerformance(0, 0, 1, 0)) == 0);
        rejected("Отрицательный оклад", () -> calc.calculate(new EmployeePerformance(-1, 80, 4, 2)));
        rejected("Отрицательный KPI", () -> calc.calculate(new EmployeePerformance(100000, -1, 4, 2)));
        rejected("Стаж меньше нуля", () -> calc.calculate(new EmployeePerformance(100000, 80, 4, -1)));
        rejected("Рейтинг 6", () -> calc.calculate(new EmployeePerformance(100000, 80, 6, 2)));
        rejected("Нет данных", () -> calc.calculate(null));
        System.out.println("PASS (" + passed + ")");
    }

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError("FAIL — " + name);
        passed++;
        System.out.println("OK — " + name);
    }

    private static void rejected(String name, Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException ex) {
            check(name, true);
            return;
        }
        throw new AssertionError("Ожидался отказ — " + name);
    }
}
