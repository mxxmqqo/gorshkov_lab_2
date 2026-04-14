package ru.vsu.gorshkov;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * тесты лексера, проверяют основные виды токенов.
 */
class LexerTest {

    @Test
    void разбиваетПростоеВыражение() {
        List<Token> tokens = new Lexer("2+3*4").tokenize();
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("2", tokens.get(0).getText());
        assertEquals(TokenType.PLUS, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.MUL, tokens.get(3).getType());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
        assertEquals(TokenType.EOF, tokens.get(5).getType());
    }

    @Test
    void читаетДробноеЧислоИИдентификаторы() {
        List<Token> tokens = new Lexer("sin(3.14) + x").tokenize();
        assertEquals(TokenType.IDENTIFIER, tokens.get(0).getType());
        assertEquals("sin", tokens.get(0).getText());
        assertEquals(TokenType.LPAREN, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals("3.14", tokens.get(2).getText());
        assertEquals(TokenType.RPAREN, tokens.get(3).getType());
        assertEquals(TokenType.PLUS, tokens.get(4).getType());
        assertEquals(TokenType.IDENTIFIER, tokens.get(5).getType());
        assertEquals("x", tokens.get(5).getText());
    }

    @Test
    void кидаетОшибкуНаНеизвестныйСимвол() {
        Lexer lexer = new Lexer("2 @ 3");
        assertThrows(CalcException.class, lexer::tokenize);
    }

    @Test
    void пропускаетПробелы() {
        List<Token> tokens = new Lexer("   42   ").tokenize();
        assertEquals(2, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("42", tokens.get(0).getText());
    }
}
