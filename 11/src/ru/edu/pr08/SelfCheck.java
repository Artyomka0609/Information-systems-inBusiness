package ru.edu.pr08;

import java.nio.file.*;
import java.util.*;

public class SelfCheck {
    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("clients", ".csv");
        try {
            Files.write(file, List.of("inn;name;email",
                    "0123456789;" + "A".repeat(45) + ";a@b",
                    "0123456789;Duplicate;new@b",
                    "12345678901;Bad INN;a@b",
                    "1234567890;" + "A".repeat(46) + ";a@b",
                    "1234567890;;a@b", "1234567890;Name;a@@b",
                    "only;two", "123456789012;B;b@c"));
            ClientRepository repository = new ClientRepository();
            ImportResult r = new ClientImporter(repository).importFile(file);
            if (r.accepted() != 2 || r.rejected() != 6 ||
                    !r.errors().stream().map(ImportError::lineNumber).toList()
                            .equals(List.of(3, 4, 5, 6, 7, 8)) ||
                    !repository.findByInn("0123456789").email().equals("a@b"))
                throw new AssertionError();
        } finally {
            Files.deleteIfExists(file);
        }
        try {
            new ClientImporter(new ClientRepository()).importFile(file);
            throw new AssertionError();
        } catch (NoSuchFileException expected) { }
        ImportResult result = new ClientImporter(new ClientRepository()).importFile(
                Path.of(args.length == 0 ? "data/sample.csv" : args[0]));
        System.out.println("Accepted: " + result.accepted() + ", rejected: " + result.rejected());
        result.errors().forEach(System.out::println);
        System.out.println("PASS");
    }
}