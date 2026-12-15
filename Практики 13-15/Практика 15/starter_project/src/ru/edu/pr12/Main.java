package ru.edu.pr12;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;

public final class Main {
    public static void main(String[] args) {
        try {
            Path path = Path.of(args.length > 0 ? args[0] : "data/sample.csv");
            NotificationService service = new NotificationService(new ChannelFactory());
            CsvReader.process(path, "type;recipient;message", (line, fields) -> {
                ChannelType type = channelType(fields[0]);
                NotificationResult result = service.notify(new NotificationRequest(type, fields[1], fields[2]));
                if (!result.success()) throw new IllegalArgumentException(result.details());
                return result.details();
            });
        } catch (IOException | IllegalArgumentException ex) {
            System.err.println("Ошибка запуска — " + ex.getMessage());
            System.exit(1);
        }
    }

    private static ChannelType channelType(String value) {
        try {
            return ChannelType.valueOf(value.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Неизвестный тип канала «" + value + "»");
        }
    }
}
