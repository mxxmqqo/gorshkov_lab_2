package ru.vsu.gorshkov;

import java.util.ArrayList;
import java.util.List;

/**
 * лексический анализатор.
 * превращает строку выражения в список токенов.
 */
public class Lexer {

    private final String source;
    private int pos;

    public Lexer(String source) {
        this.source = source == null ? "" : source;
        this.pos = 0;
    }

    /**
     * разбирает всю строку и возвращает список токенов.
     * в конце всегда добавляется токен EOF.
     */
    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < source.length()) {
            char c = source.charAt(pos);

            // пропускаем пробелы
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

            // простые односимвольные токены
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

    /** читает число (целое или дробное). */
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

    /** читает имя переменной или функции. */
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

    /** возвращает токен для одиночного символа или null, если символ не операция. */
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
