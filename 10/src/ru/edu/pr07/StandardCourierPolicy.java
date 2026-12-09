package ru.edu.pr07;

public class StandardCourierPolicy implements DeliveryPolicy {
    public boolean supports(DeliveryRequest r) {
        return r.weightKg() <= 30 && r.distanceKm() <= 100;
    }
    public double calculateCost(DeliveryRequest r) {
        return 100 + 10 * r.distanceKm() + 2 * r.weightKg();
    }
}