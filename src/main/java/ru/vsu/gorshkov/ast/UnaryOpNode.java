package ru.vsu.gorshkov.ast;

import ru.vsu.gorshkov.CalcException;

import java.util.Map;

/**
 * унарная операция. в нашем калькуляторе это унарный плюс или минус.
 */
public class UnaryOpNode implements Node {

    private final char op;
    private final Node operand;

    /**
     * создаёт узел унарной операции.
     *
     * @param op      символ операции, ожидается '+' или '-'
     * @param operand операнд, к которому применяется операция
     */
    public UnaryOpNode(char op, Node operand) {
        this.op = op;
        this.operand = operand;
    }

    /**
     * вычисляет значение операнда и применяет к нему операцию.
     *
     * @param variables значения переменных
     * @return результат применения унарной операции
     * @throws CalcException если операция неизвестна
     */
    @Override
    public double eval(Map<String, Double> variables) {
        double v = operand.eval(variables);
        return switch (op) {
            case '+' -> v;
            case '-' -> -v;
            default -> throw new CalcException("неизвестная унарная операция '" + op + "'");
        };
    }
}
