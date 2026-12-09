package ru.edu.pr08;

public class ClientCsvParser {
    public ClientDraft parse(String line, int lineNumber) {
        String[] fields = line.split(";", -1);
        if (fields.length != 3) throw new IllegalArgumentException("Ожидалось три поля");
        return new ClientDraft(fields[0].strip(), fields[1].strip(), fields[2].strip());
    }
}