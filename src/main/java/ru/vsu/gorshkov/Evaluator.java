package ru.vsu.gorshkov;

import ru.vsu.gorshkov.ast.FunctionNode;
import ru.vsu.gorshkov.ast.Node;
import ru.vsu.gorshkov.ast.VariableNode;

import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * высокоуровневый фасад, который связывает лексер, парсер и вычисление.
 * также умеет искать имена переменных в готовом дереве.
 */
public class Evaluator {

    /** разбирает строку и возвращает готовое дерево. */
    public Node parse(String expression) {
        Lexer lexer = new Lexer(expression);
        Parser parser = new Parser(lexer.tokenize());
        return parser.parse();
    }

    /** разбирает и сразу считает значение. */
    public double evaluate(String expression, Map<String, Double> variables) {
        return parse(expression).eval(variables);
    }

    /**
     * собирает все уникальные имена переменных в дереве.
     * имена функций переменными не считаются.
     * порядок сохраняется, чтобы пользователя спрашивали в порядке встречи.
     */
    public Set<String> collectVariables(Node root) {
        Set<String> result = new LinkedHashSet<>();
        walk(root, result);
        return result;
    }

    /** рекурсивный обход дерева через reflection, чтобы не плодить visitor. */
    private void walk(Node node, Set<String> acc) {
        if (node == null) {
            return;
        }
        if (node instanceof VariableNode v) {
            acc.add(v.getName());
            return;
        }
        if (node instanceof FunctionNode) {
            // у функции дети это список args, пройдём по полям
        }
        for (Field f : node.getClass().getDeclaredFields()) {
            f.setAccessible(true);
            try {
                Object value = f.get(node);
                if (value instanceof Node child) {
                    walk(child, acc);
                } else if (value instanceof Iterable<?> it) {
                    for (Object o : it) {
                        if (o instanceof Node child) {
                            walk(child, acc);
                        }
                    }
                }
            } catch (IllegalAccessException ignored) {
                // пропускаем, если до поля не добраться
            }
        }
    }
}
