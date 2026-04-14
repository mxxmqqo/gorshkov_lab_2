package ru.vsu.gorshkov;

/**
 * один токен, который выдал лексер.
 * хранит тип, исходный текст и позицию в строке (для сообщений об ошибках).
 */
public class Token {

    private final TokenType type;
    private final String text;
    private final int position;

    /**
     * создаёт токен.
     *
     * @param type     тип токена
     * @param text     текст, как он записан в исходной строке
     * @param position позиция начала токена в исходной строке
     */
    public Token(TokenType type, String text, int position) {
        this.type = type;
        this.text = text;
        this.position = position;
    }

    /**
     * @return тип токена
     */
    public TokenType getType() {
        return type;
    }

    /**
     * @return исходный текст токена
     */
    public String getText() {
        return text;
    }

    /**
     * @return позиция начала токена в исходной строке
     */
    public int getPosition() {
        return position;
    }

    /**
     * @return строковое представление в формате "тип(текст)", удобно при отладке
     */
    @Override
    public String toString() {
        return type + "(" + text + ")";
    }
}
