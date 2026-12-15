package ru.edu.pr11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BonusCalculatorTest {
    private final BonusCalculator calculator = new BonusCalculator();
    private static final double EPS = 0.000001;

    @Test
    void negativeSalaryMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> bonus(-1, 80, 4, 2));
    }

    @Test
    void negativeKpiMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> bonus(100000, -0.01, 4, 2));
    }

    @Test
    void negativeYearsMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> bonus(100000, 80, 4, -1));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 6})
    void invalidRating(int rating) {
        assertThrows(IllegalArgumentException.class, () -> bonus(100000, 80, rating, 2));
    }

    @Test
    void missingEmployee() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(null));
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void invalidSalary(double value) {
        assertThrows(IllegalArgumentException.class, () -> bonus(value, 80, 4, 2));
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void invalidKpi(double value) {
        assertThrows(IllegalArgumentException.class, () -> bonus(100000, value, 4, 2));
    }

    @ParameterizedTest
    @CsvSource({"79.99, 5000", "80.00, 15000", "80.01, 15000"})
    void boundaryAtEightyPercent(double kpi, double expected) {
        EmployeePerformance employee = new EmployeePerformance(100000, kpi, 4, 2);
        double actual = calculator.calculate(employee);
        assertEquals(expected, actual, EPS);
    }

    @Test
    void zeroSalary() {
        assertEquals(0, bonus(0, 100, 5, 6), EPS);
    }

    @Test
    void minimumInputs() {
        assertEquals(50, bonus(1000, 0, 1, 0), EPS);
    }

    @Test
    void topRating() {
        assertEquals(20000, bonus(100000, 100, 5, 2), EPS);
    }

    @Test
    void fiveYears() {
        assertEquals(15000, bonus(100000, 100, 4, 5), EPS);
    }

    @Test
    void sixYears() {
        assertEquals(17000, bonus(100000, 100, 4, 6), EPS);
    }

    @Test
    void bothIncrements() {
        assertEquals(22000, bonus(100000, 100, 5, 6), EPS);
    }

    @Test
    void repeatCalculation() {
        var employee = new EmployeePerformance(100000, 90, 4, 1);
        assertEquals(15000, calculator.calculate(employee), EPS);
        assertEquals(15000, calculator.calculate(employee), EPS);
    }

    @ParameterizedTest
    @CsvSource({"79.99,4,2,7250", "80,4,2,21750", "100,5,6,31900"})
    void variantEight(double kpi, int rating, int years, double expected) {
        var calculator8 = new BonusCalculator(BonusPolicy.VARIANT_8);
        var employee = new EmployeePerformance(100000, kpi, rating, years);
        assertEquals(expected, calculator8.calculate(employee), EPS);
    }

    @Test
    void roundOnce() {
        var calculator8 = new BonusCalculator(BonusPolicy.VARIANT_8);
        assertEquals(0.01, calculator8.calculate(new EmployeePerformance(0.08, 0, 1, 0)), EPS);
    }

    private double bonus(double salary, double kpi, int rating, int years) {
        return calculator.calculate(new EmployeePerformance(salary, kpi, rating, years));
    }
}

