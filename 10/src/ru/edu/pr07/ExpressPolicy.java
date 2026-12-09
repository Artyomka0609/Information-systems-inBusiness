package ru.edu.pr07;

public class ExpressPolicy implements DeliveryPolicy {
    public boolean supports(DeliveryRequest r) {
        return r.weightKg() <= 10 && r.distanceKm() <= 30;
    }
    public double calculateCost(DeliveryRequest r) {
        return 200 + 20 * r.distanceKm() + 5 * r.weightKg();
    }
}