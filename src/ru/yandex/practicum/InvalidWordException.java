package ru.yandex.practicum;

public class InvalidWordException extends IllegalArgumentException {
    public InvalidWordException(String message) {
        super(message);
    }
}
