package ru.vsu.gorshkov.ast;

import java.util.Map;

/**
 * узел-число, просто хранит постоянное значение.
 */
public class NumberNode implements Node {

    private final double value;

    /**
     * создаёт узел-число.
     *
     * @param value значение, которое узел всегда возвращает
     */
    public NumberNode(double value) {
        this.value = value;
    }

    /**
     * возвращает хранимое значение, переменные игнорируются.
     *
     * @param variables значения переменных, не используются
     * @return число, заданное в конструкторе
     */
    @Override
    public double eval(Map<String, Double> variables) {
        return value;
    }
}
