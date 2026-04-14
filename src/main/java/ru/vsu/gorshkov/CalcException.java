package ru.vsu.gorshkov;

/**
 * исключение для всех ошибок калькулятора: разбор, вычисление, деление на ноль и т.п.
 */
public class CalcException extends RuntimeException {

    /**
     * создаёт исключение с текстом причины.
     *
     * @param message текст сообщения об ошибке
     */
    public CalcException(String message) {
        super(message);
    }
}
