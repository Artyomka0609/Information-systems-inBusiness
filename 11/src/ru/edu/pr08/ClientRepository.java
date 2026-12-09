package ru.edu.pr08;

import java.util.*;

public class ClientRepository {
    private final Map<String, Client> data = new HashMap<>();

    public void save(Client client) {
        if (data.putIfAbsent(client.inn(), client) != null)
            throw new IllegalArgumentException("ИНН уже зарегистрирован");
    }
    public Client findByInn(String inn) { return data.get(inn); }
}