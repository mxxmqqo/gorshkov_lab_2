package ru.vsu.gorshkov;

import java.util.ArrayList;
import java.util.List;

/**
 * лексический анализатор.
 * превращает исходную строку выражения в список токенов.
 */
public class Lexer {

    private final String source;
    private int pos;

    /**
     * создаёт лексер для заданной строки.
     *
     * @param source исходное выражение, может быть пустой строкой или null
     */
    public Lexer(String source) {
        this.source = source == null ? "" : source;
        this.pos = 0;
    }

    /**
     * разбивает всю строку на токены.
     * в конец списка всегда добавляется токен типа EOF.
     *
     * @return список токенов
     * @throws CalcException если встретился неизвестный символ или некорректное число
     */
    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < source.length()) {
            char c = source.charAt(pos);

            // пропускаем пробелы и табы
            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }

            if (Character.isDigit(c) || c == '.') {
                tokens.add(readNumber());
                continue;
            }

            if (Character.isLetter(c) || c == '_') {
                tokens.add(readIdentifier());
                continue;
            }

            Token single = readSingleCharToken(c);
            if (single != null) {
                tokens.add(single);
                pos++;
                continue;
            }

            throw new CalcException("неизвестный символ '" + c + "' на позиции " + pos);
        }
        tokens.add(new Token(TokenType.EOF, "", pos));
        return tokens;
    }

    /**
     * читает число целое или дробное.
     *
     * @return токен типа NUMBER
     * @throws CalcException если вместо числа оказалась одна точка
     */
    private Token readNumber() {
        int start = pos;
        boolean hasDot = false;
        while (pos < source.length()) {
            char c = source.charAt(pos);
            if (Character.isDigit(c)) {
                pos++;
            } else if (c == '.' && !hasDot) {
                hasDot = true;
                pos++;
            } else {
                break;
            }
        }
        String text = source.substring(start, pos);
        if (text.equals(".")) {
            throw new CalcException("некорректное число на позиции " + start);
        }
        return new Token(TokenType.NUMBER, text, start);
    }

    /**
     * читает имя переменной или функции.
     * имя начинается с буквы или подчёркивания, дальше могут быть цифры.
     *
     * @return токен типа IDENTIFIER
     */
    private Token readIdentifier() {
        int start = pos;
        while (pos < source.length()) {
            char c = source.charAt(pos);
            if (Character.isLetterOrDigit(c) || c == '_') {
                pos++;
            } else {
                break;
            }
        }
        return new Token(TokenType.IDENTIFIER, source.substring(start, pos), start);
    }

    /**
     * пробует создать токен для одиночного символа операции или скобки.
     *
     * @param c символ
     * @return токен или null, если символ не является операцией
     */
    private Token readSingleCharToken(char c) {
        return switch (c) {
            case '+' -> new Token(TokenType.PLUS, "+", pos);
            case '-' -> new Token(TokenType.MINUS, "-", pos);
            case '*' -> new Token(TokenType.MUL, "*", pos);
            case '/' -> new Token(TokenType.DIV, "/", pos);
            case '^' -> new Token(TokenType.POW, "^", pos);
            case '(' -> new Token(TokenType.LPAREN, "(", pos);
            case ')' -> new Token(TokenType.RPAREN, ")", pos);
            case ',' -> new Token(TokenType.COMMA, ",", pos);
            default -> null;
        };
    }
}
