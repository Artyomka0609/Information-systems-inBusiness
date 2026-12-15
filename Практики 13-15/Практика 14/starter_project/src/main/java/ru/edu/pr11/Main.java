package ru.edu.pr11;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;

public final class Main {
    public static void main(String[] args) {
        try {
            Path path = Path.of(args.length > 0 ? args[0] : "data/sample.csv");
            BonusCalculator calculator = new BonusCalculator(BonusPolicy.VARIANT_8);
            CsvReader.process(path, "salary;kpi;rating;years", (line, fields) -> {
                var employee = new EmployeePerformance(number(fields[0]), number(fields[1]),
                        integer(fields[2], "Рейтинг"), integer(fields[3], "Стаж"));
                return String.format(Locale.ROOT, "Премия %.2f", calculator.calculate(employee));
            });
        } catch (IOException | IllegalArgumentException ex) {
            System.err.println("Ошибка запуска — " + ex.getMessage());
            System.exit(1);
        }
    }

    private static double number(String text) {
        if (!text.matches("[+-]?(?:[0-9]+(?:[.,][0-9]*)?|[.,][0-9]+)")) {
            throw new IllegalArgumentException("Неверное число «" + text + "»");
        }
        return Double.parseDouble(text.replace(',', '.'));
    }

    private static int integer(String value, String field) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(field + " — укажите целое число");
        }
    }
}
