package ru.edu.pr11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BiFunction;

public final class CsvReader {
    private CsvReader() {}

    // Формат исходного набора — одна строка на запись, поля без кавычек.
    public static void process(Path path, String header, BiFunction<Integer, String[], String> handler)
            throws IOException {
        try (var reader = Files.newBufferedReader(path)) {
            String first = reader.readLine();
            if (first == null || !header.equals(first.replace("\uFEFF", "").strip())) {
                throw new IllegalArgumentException("Ожидается заголовок " + header);
            }
            int columns = header.split(";").length;
            int line = 1;
            String row;
            while ((row = reader.readLine()) != null) {
                line++;
                try {
                    String[] fields = row.split(";", -1);
                    if (fields.length != columns) throw new IllegalArgumentException("Неверное число полей");
                    for (int i = 0; i < fields.length; i++) fields[i] = fields[i].strip();
                    System.out.println(line + " OK — " + handler.apply(line, fields));
                } catch (IllegalArgumentException | IllegalStateException ex) {
                    System.out.println(line + " ОШИБКА — " + ex.getMessage());
                }
            }
        }
    }
}
