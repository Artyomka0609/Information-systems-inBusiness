package ru.edu.pr07;

public class EconomyPolicy implements DeliveryPolicy {
    public boolean supports(DeliveryRequest r) {
        return r.weightKg() <= 20 && r.distanceKm() <= 50;
    }
    public double calculateCost(DeliveryRequest r) {
        return Math.max(45, 5 * r.distanceKm() + r.weightKg());
    }
}