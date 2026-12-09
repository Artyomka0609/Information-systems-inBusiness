package ru.edu.pr06;

public enum Category {
    COMPUTER, DISPLAY, PERIPHERAL, NETWORK, STORAGE;

    public static Category parse(String value) {
        return "45".equals(value) ? STORAGE : valueOf(value);
    }
}