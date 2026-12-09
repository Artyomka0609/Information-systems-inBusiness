package ru.edu.pr07;

public class DeliveryPolicyFactory {
    public DeliveryPolicy get(DeliveryType type) {
        if (type == null) throw new IllegalArgumentException("Укажите тип доставки");
        return type.policy();
    }
}