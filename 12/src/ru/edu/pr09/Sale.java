package ru.edu.pr09;

public record Sale(String id, String manager, String region, double amount) {
    public Sale {
        if (id == null || id.isBlank() || manager == null || manager.isBlank()
                || region == null || region.isBlank())
            throw new IllegalArgumentException("Заполните код, менеджера и регион");
        if (!Double.isFinite(amount) || amount < 0)
            throw new IllegalArgumentException("Недопустимая сумма");
    }
}