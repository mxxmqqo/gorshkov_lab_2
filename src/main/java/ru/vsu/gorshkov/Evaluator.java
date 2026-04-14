package ru.vsu.gorshkov;

import ru.vsu.gorshkov.ast.Node;
import ru.vsu.gorshkov.ast.VariableNode;

import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * высокоуровневый фасад, который связывает лексер, парсер и вычисление.
 * также умеет находить имена всех переменных в готовом дереве.
 */
public class Evaluator {

    /**
     * разбирает строку в дерево выражения.
     *
     * @param expression исходное выражение
     * @return корень синтаксического дерева
     * @throws CalcException при лексической или синтаксической ошибке
     */
    public Node parse(String expression) {
        Lexer lexer = new Lexer(expression);
        Parser parser = new Parser(lexer.tokenize());
        return parser.parse();
    }

    /**
     * разбирает строку и сразу же вычисляет значение.
     *
     * @param expression исходное выражение
     * @param variables  значения переменных, может быть пустой картой
     * @return численный результат
     * @throws CalcException при ошибке разбора или вычисления
     */
    public double evaluate(String expression, Map<String, Double> variables) {
        return parse(expression).eval(variables);
    }

    /**
     * собирает все уникальные имена переменных в дереве.
     * имена функций переменными не считаются.
     * порядок сохраняется, чтобы у пользователя можно было спрашивать значения в порядке встречи.
     *
     * @param root корень дерева выражения
     * @return множество имён переменных, порядок добавления сохранён
     */
    public Set<String> collectVariables(Node root) {
        Set<String> result = new LinkedHashSet<>();
        walk(root, result);
        return result;
    }

    /**
     * рекурсивно обходит дерево и складывает имена переменных в аккумулятор.
     * обход идёт через reflection по полям-потомкам, чтобы не плодить visitor-классы.
     *
     * @param node текущий узел
     * @param acc  множество для накопления имён
     */
    private void walk(Node node, Set<String> acc) {
        if (node == null) {
            return;
        }
        if (node instanceof VariableNode v) {
            acc.add(v.getName());
            return;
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
