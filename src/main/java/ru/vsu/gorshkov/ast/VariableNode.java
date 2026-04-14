package ru.vsu.gorshkov.ast;

import ru.vsu.gorshkov.CalcException;

import java.util.Map;

/**
 * узел-переменная. при вычислении берёт значение из карты переменных.
 */
public class VariableNode implements Node {

    private final String name;

    /**
     * создаёт узел-переменную.
     *
     * @param name имя переменной
     */
    public VariableNode(String name) {
        this.name = name;
    }

    /**
     * @return имя переменной
     */
    public String getName() {
        return name;
    }

    /**
     * достаёт значение переменной из карты.
     *
     * @param variables значения переменных по именам
     * @return значение этой переменной
     * @throws CalcException если переменной нет в карте
     */
    @Override
    public double eval(Map<String, Double> variables) {
        if (variables == null || !variables.containsKey(name)) {
            throw new CalcException("не задано значение переменной '" + name + "'");
        }
        return variables.get(name);
    }
}
