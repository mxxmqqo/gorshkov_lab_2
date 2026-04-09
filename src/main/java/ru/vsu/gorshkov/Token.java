package ru.vsu.gorshkov;

/**
 * один токен, полученный лексером.
 * хранит тип, текст и позицию в исходной строке.
 */
public class Token {

    private final TokenType type;
    private final String text;
    private final int position;

    public Token(TokenType type, String text, int position) {
        this.type = type;
        this.text = text;
        this.position = position;
    }

    /** возвращает тип токена. */
    public TokenType getType() {
        return type;
    }

    /** возвращает исходный текст токена. */
    public String getText() {
        return text;
    }

    /** позиция начала токена в исходной строке. */
    public int getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return type + "(" + text + ")";
    }
}
