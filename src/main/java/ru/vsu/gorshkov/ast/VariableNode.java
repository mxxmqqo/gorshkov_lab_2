package ru.vsu.gorshkov.ast;

import ru.vsu.gorshkov.CalcException;

import java.util.Map;

/**
 * узел-переменная. при вычислении берёт значение из карты переменных.
 */
public class VariableNode implements Node {

    private final String name;

    public VariableNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public double eval(Map<String, Double> variables) {
        if (variables == null || !variables.containsKey(name)) {
            throw new CalcException("не задано значение переменной '" + name + "'");
        }
        return variables.get(name);
    }
}
