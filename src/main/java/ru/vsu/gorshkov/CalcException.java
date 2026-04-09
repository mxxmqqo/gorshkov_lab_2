package ru.vsu.gorshkov;

/**
 * исключение, которое кидается при ошибках разбора или вычисления.
 */
public class CalcException extends RuntimeException {
    public CalcException(String message) {
        super(message);
    }
}
