package ru.edu.pr11;

public record EmployeePerformance(double salary, double kpiPercent, int rating, int years) {
    public EmployeePerformance {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Оклад должен быть конечным числом не меньше нуля");
        }
        if (!Double.isFinite(kpiPercent) || kpiPercent < 0) {
            throw new IllegalArgumentException("KPI должен быть конечным числом не меньше нуля");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Рейтинг должен быть от 1 до 5");
        }
        if (years < 0) {
            throw new IllegalArgumentException("Стаж не может быть отрицательным");
        }
    }
}
