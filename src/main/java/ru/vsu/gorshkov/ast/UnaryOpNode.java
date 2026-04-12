package ru.vsu.gorshkov.ast;

import ru.vsu.gorshkov.CalcException;

import java.util.Map;

/**
 * унарная операция, в нашем калькуляторе это унарный минус или плюс.
 */
public class UnaryOpNode implements Node {

    private final char op;
    private final Node operand;

    public UnaryOpNode(char op, Node operand) {
        this.op = op;
        this.operand = operand;
    }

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
