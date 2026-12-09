package ru.edu.pr08;

import java.nio.file.*;
import java.io.*;
import java.util.*;

public class ClientImporter {
    private final ClientCsvParser parser = new ClientCsvParser();
    private final ClientValidator validator = new ClientValidator();
    private final ClientRepository repository;

    public ClientImporter(ClientRepository repository) { this.repository = repository; }

    public ImportResult importFile(Path path) throws IOException {
        ImportResult result = new ImportResult();
        try (BufferedReader input = Files.newBufferedReader(path)) {
            if (!"inn;name;email".equals(input.readLine()))
                throw new IOException("Ожидался заголовок inn;name;email");
            int number = 1;
            String line;
            while ((line = input.readLine()) != null) {
                number++;
                try {
                    ClientDraft draft = parser.parse(line, number);
                    List<String> errors = validator.validate(draft);
                    if (!errors.isEmpty())
                        throw new IllegalArgumentException(String.join(", ", errors));
                    repository.save(new Client(draft.inn(), draft.name(), draft.email()));
                    result.addAccepted();
                } catch (IllegalArgumentException ex) {
                    result.addError(new ImportError(number, ex.getMessage()));
                }
            }
        }
        return result;
    }
}