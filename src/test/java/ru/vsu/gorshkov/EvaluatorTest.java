package ru.vsu.gorshkov;

import org.junit.jupiter.api.Test;
import ru.vsu.gorshkov.ast.Node;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * тесты фасада evaluator, проверяют вычисление с переменными и функциями.
 */
class EvaluatorTest {

    private final Evaluator evaluator = new Evaluator();
    private static final double EPS = 1e-9;

    @Test
    void вычисляетАрифметику() {
        assertEquals(6.0, evaluator.evaluate("1 + 2 + 3", Map.of()), EPS);
        assertEquals(2.0, evaluator.evaluate("10 / 5", Map.of()), EPS);
    }

    @Test
    void вычисляетВыражениеСПеременными() {
        Map<String, Double> vars = new HashMap<>();
        vars.put("x", 3.0);
        vars.put("y", 4.0);
        assertEquals(25.0, evaluator.evaluate("x*x + y*y", vars), EPS);
    }

    @Test
    void работаютФункции() {
        assertEquals(0.0, evaluator.evaluate("sin(0)", Map.of()), EPS);
        assertEquals(1.0, evaluator.evaluate("cos(0)", Map.of()), EPS);
        assertEquals(4.0, evaluator.evaluate("sqrt(16)", Map.of()), EPS);
        assertEquals(8.0, evaluator.evaluate("pow(2, 3)", Map.of()), EPS);
        assertEquals(5.0, evaluator.evaluate("abs(-5)", Map.of()), EPS);
    }

    @Test
    void собираетИменаПеременных() {
        Node tree = evaluator.parse("a + sin(b) * c - a");
        Set<String> vars = evaluator.collectVariables(tree);
        assertEquals(3, vars.size());
        assertTrue(vars.contains("a"));
        assertTrue(vars.contains("b"));
        assertTrue(vars.contains("c"));
    }

    @Test
    void ошибкаНаДелениеНаНоль() {
        assertThrows(CalcException.class, () -> evaluator.evaluate("1/0", Map.of()));
    }

    @Test
    void ошибкаЕслиПеременнаяНеЗадана() {
        assertThrows(CalcException.class, () -> evaluator.evaluate("x + 1", Map.of()));
    }

    @Test
    void ошибкаНаНеизвестнуюФункцию() {
        assertThrows(CalcException.class, () -> evaluator.evaluate("foo(1)", Map.of()));
    }
}
