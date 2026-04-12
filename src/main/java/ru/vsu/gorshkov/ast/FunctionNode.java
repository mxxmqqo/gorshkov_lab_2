package ru.vsu.gorshkov.ast;

import ru.vsu.gorshkov.CalcException;

import java.util.List;
import java.util.Map;

/**
 * вызов функции с одним или двумя аргументами.
 * поддерживаются sin, cos, tan, sqrt, abs, exp, ln, log, pow.
 */
public class FunctionNode implements Node {

    private final String name;
    private final List<Node> args;

    public FunctionNode(String name, List<Node> args) {
        this.name = name;
        this.args = args;
    }

    @Override
    public double eval(Map<String, Double> variables) {
        switch (name) {
            case "sin":
                checkArgs(1);
                return Math.sin(args.get(0).eval(variables));
            case "cos":
                checkArgs(1);
                return Math.cos(args.get(0).eval(variables));
            case "tan":
                checkArgs(1);
                return Math.tan(args.get(0).eval(variables));
            case "sqrt": {
                checkArgs(1);
                double v = args.get(0).eval(variables);
                if (v < 0) {
                    throw new CalcException("sqrt от отрицательного числа");
                }
                return Math.sqrt(v);
            }
            case "abs":
                checkArgs(1);
                return Math.abs(args.get(0).eval(variables));
            case "exp":
                checkArgs(1);
                return Math.exp(args.get(0).eval(variables));
            case "ln": {
                checkArgs(1);
                double v = args.get(0).eval(variables);
                if (v <= 0) {
                    throw new CalcException("ln от неположительного числа");
                }
                return Math.log(v);
            }
            case "log": {
                checkArgs(1);
                double v = args.get(0).eval(variables);
                if (v <= 0) {
                    throw new CalcException("log от неположительного числа");
                }
                return Math.log10(v);
            }
            case "pow":
                checkArgs(2);
                return Math.pow(args.get(0).eval(variables), args.get(1).eval(variables));
            default:
                throw new CalcException("неизвестная функция '" + name + "'");
        }
    }

    /** проверка количества аргументов функции. */
    private void checkArgs(int expected) {
        if (args.size() != expected) {
            throw new CalcException("функция '" + name + "' ожидает " + expected + " аргумент(ов), а получила " + args.size());
        }
    }
}
