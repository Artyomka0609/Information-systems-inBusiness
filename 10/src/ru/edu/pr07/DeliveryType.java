package ru.edu.pr07;

public enum DeliveryType {
    STANDARD(new StandardCourierPolicy()),
    EXPRESS(new ExpressPolicy()),
    PICKUP(new PickupPolicy()),
    ECONOMY(new EconomyPolicy());

    private final DeliveryPolicy policy;

    DeliveryType(DeliveryPolicy policy) {
        this.policy = policy;
    }

    DeliveryPolicy policy() {
        return policy;
    }
}