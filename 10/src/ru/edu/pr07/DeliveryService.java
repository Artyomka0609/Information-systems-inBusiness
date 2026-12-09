package ru.edu.pr07;

public class DeliveryService {
    private final DeliveryPolicyFactory factory;
    public DeliveryService(DeliveryPolicyFactory factory) { this.factory = factory; }

    public double calculate(DeliveryRequest r) {
        if (r == null) throw new IllegalArgumentException("Заказ отсутствует");
        DeliveryPolicy policy = factory.get(r.type());
        if (!policy.supports(r))
            throw new IllegalArgumentException("Вес или расстояние вне условий " + r.type());
        return policy.calculateCost(r);
    }
}