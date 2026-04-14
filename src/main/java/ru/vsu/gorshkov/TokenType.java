package ru.vsu.gorshkov;

/**
 * типы токенов, которые различает лексер.
 * числа, идентификаторы, знаки операций, скобки, запятая и маркер конца.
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
