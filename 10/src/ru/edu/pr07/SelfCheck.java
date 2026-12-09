package ru.edu.pr07;

import java.nio.file.*;

public class SelfCheck {
    private static final DeliveryService service = new DeliveryService(new DeliveryPolicyFactory());
    private static double price(DeliveryType type, double km, double kg) {
        return service.calculate(new DeliveryRequest(type, km, kg, 1000));
    }
    private static void equal(double actual, double expected) {
        if (Math.abs(actual - expected) > 0.000001) throw new AssertionError(actual);
    }
    private static void rejected(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException ex) { return; }
        throw new AssertionError("Expected an error");
    }
    public static void main(String[] args) throws Exception {
        equal(price(DeliveryType.PICKUP, 0, 10), 0);
        equal(price(DeliveryType.STANDARD, 12, 4.5), 229);
        equal(price(DeliveryType.EXPRESS, 30, 10), 850);
        equal(price(DeliveryType.ECONOMY, 8, 4), 45);
        equal(price(DeliveryType.ECONOMY, 8, 5), 45);
        equal(price(DeliveryType.ECONOMY, 8, 6), 46);
        rejected(() -> price(DeliveryType.EXPRESS, 30.1, 10));
        rejected(() -> price(null, 2, 1));
        rejected(() -> price(DeliveryType.ECONOMY, 2, Double.NaN));
        rejected(() -> price(DeliveryType.PICKUP, 1, 10));
        for (String line : Files.readAllLines(Path.of(args.length == 0
                ? "data/sample.csv" : args[0])).stream().skip(1).toList()) {
            String[] f = line.split(";", -1);
            if (f.length != 4) throw new IllegalArgumentException("Expected 4 fields");
            DeliveryRequest request = new DeliveryRequest(DeliveryType.valueOf(f[0]),
                    Double.parseDouble(f[1]), Double.parseDouble(f[2]), Double.parseDouble(f[3]));
            System.out.println(request.type() + " " + service.calculate(request));
        }
        System.out.println("PASS");
    }
}