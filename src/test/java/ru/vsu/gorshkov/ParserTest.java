package ru.vsu.gorshkov;

import org.junit.jupiter.api.Test;
import ru.vsu.gorshkov.ast.Node;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * тесты парсера, заодно проверяют приоритет операций через результат eval.
 */
class ParserTest {

    private Node parse(String expr) {
        return new Parser(new Lexer(expr).tokenize()).parse();
    }

    @Test
    void приоритетУмноженияВышеСложения() {
        assertEquals(14.0, parse("2 + 3 * 4").eval(Map.of()));
    }

    @Test
    void скобкиМеняютПриоритет() {
        assertEquals(20.0, parse("(2 + 3) * 4").eval(Map.of()));
    }

    @Test
    void степеньПравоассоциативна() {
        // 2^(3^2) = 512, а не (2^3)^2 = 64
        assertEquals(512.0, parse("2 ^ 3 ^ 2").eval(Map.of()));
    }

    @Test
    void унарныйМинус() {
        assertEquals(-5.0, parse("-5").eval(Map.of()));
        assertEquals(1.0, parse("3 + -2").eval(Map.of()));
    }

    @Test
    void ошибкаПриНезакрытойСкобке() {
        assertThrows(CalcException.class, () -> parse("(2 + 3"));
    }

    @Test
    void ошибкаПриПустомВыражении() {
        assertThrows(CalcException.class, () -> parse(""));
    }

    @Test
    void ошибкаПриЛишнемСимволеВКонце() {
        assertThrows(CalcException.class, () -> parse("2 + 3 )"));
    }
}
