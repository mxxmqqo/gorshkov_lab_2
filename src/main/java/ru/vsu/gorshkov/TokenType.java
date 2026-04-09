package ru.vsu.gorshkov;

/**
 * тип токена, на которые разбивается исходная строка выражения.
 */
public enum TokenType {
    NUMBER,
    IDENTIFIER,
    PLUS,
    MINUS,
    MUL,
    DIV,
    POW,
    LPAREN,
    RPAREN,
    COMMA,
    EOF
}
