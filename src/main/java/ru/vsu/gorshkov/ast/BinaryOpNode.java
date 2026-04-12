package ru.vsu.gorshkov.ast;

import ru.vsu.gorshkov.CalcException;

import java.util.Map;

/**
 * бинарная операция над двумя узлами.
 * поддерживает +, -, *, / и возведение в степень ^.
 */
public class BinaryOpNode implements Node {

    private final char op;
    private final Node left;
    private final Node right;

    public BinaryOpNode(char op, Node left, Node right) {
        this.op = op;
        this.left = left;
        this.right = right;
    }

    @Override
    public double eval(Map<String, Double> variables) {
        double a = left.eval(variables);
        double b = right.eval(variables);
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> {
                if (b == 0.0) {
                    throw new CalcException("деление на ноль");
                }
                yield a / b;
            }
            case '^' -> Math.pow(a, b);
            default -> throw new CalcException("неизвестная бинарная операция '" + op + "'");
        };
    }
}
