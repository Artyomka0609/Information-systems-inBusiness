package ru.edu.pr12;

import java.util.Map;

import static ru.edu.pr12.ChannelType.*;

public final class SelfCheck {
    private static int passed;

    public static void main(String[] args) {
        passed = 0;
        var factory = new ChannelFactory();
        var service = new NotificationService(factory);
        check("Нет запроса", !service.notify(null).success());
        check("Нет типа", !service.notify(new NotificationRequest(null, "u-1", "x")).success());
        check("Нет адресата", !service.notify(new NotificationRequest(SMS, null, "x")).success());
        check("Нет текста", !service.notify(new NotificationRequest(INTERNAL, "u-1", null)).success());
        check("Только пробелы", !service.notify(new NotificationRequest(INTERNAL, "u-1", "  ")).success());
        check("Один символ", service.notify(new NotificationRequest(INTERNAL, "u-1", "Я")).success());
        check("45 символов", service.notify(new NotificationRequest(INTERNAL, "u-1", "я".repeat(45))).success());
        check("45 эмодзи", service.notify(new NotificationRequest(INTERNAL, "u-1", "🙂".repeat(45))).success());
        check("46 символов", !service.notify(new NotificationRequest(INTERNAL, "u-1", "я".repeat(46))).success());
        check("SMS из 7 цифр", !service.notify(new NotificationRequest(SMS, "+1234567", "x")).success());
        check("SMS из 8 цифр", service.notify(new NotificationRequest(SMS, "+12345678", "x")).success());
        check("SMS из 15 цифр", service.notify(new NotificationRequest(SMS, "+123456789012345", "x")).success());
        check("SMS из 16 цифр", !service.notify(new NotificationRequest(SMS, "+1234567890123456", "x")).success());
        verifyChannel(factory.get(EMAIL), EMAIL, "user@example.com", "user@@example.com");
        verifyChannel(factory.get(SMS), SMS, "+79990000000", "123");
        verifyChannel(factory.get(INTERNAL), INTERNAL, "u-100", "guest");
        verifyChannel(factory.get(PUSH), PUSH, "device-a1", "device-");

        var fake = new TestChannel();
        var testService = new NotificationService(new ChannelFactory(Map.of(EMAIL, fake)));
        var request = new NotificationRequest(EMAIL, "test", "x");
        check("Незарегистрированный тип", !testService.notify(new NotificationRequest(SMS, "+79990000000", "x")).success());
        check("Отказ без отправки", !testService.notify(new NotificationRequest(EMAIL, "bad", "x")).success()
                && fake.calls == 0);
        check("Подмена канала и повтор", testService.notify(request).success()
                && testService.notify(request).success() && fake.calls == 2);
        System.out.println("PASS (" + passed + ")");
    }

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError("FAIL — " + name);
        passed++;
        System.out.println("OK — " + name);
    }

    private static void verifyChannel(NotificationChannel channel, ChannelType type, String valid, String invalid) {
        var good = new NotificationRequest(type, valid, "x");
        var bad = new NotificationRequest(type, invalid, "x");
        check(type + " принимает адрес", channel.supports(good) && channel.send(good).success());
        check(type + " отклоняет ошибку", !channel.supports(bad) && !channel.send(bad).success());
    }

    private static final class TestChannel implements NotificationChannel {
        private int calls;

        @Override
        public boolean supports(NotificationRequest request) {
            return request != null && request.type() == EMAIL && "test".equals(request.recipient());
        }

        @Override
        public NotificationResult send(NotificationRequest request) {
            if (!supports(request) || !request.hasMessage()) return NotificationResult.error("Отказ");
            calls++;
            return new NotificationResult(true, "Тест");
        }
    }
}
