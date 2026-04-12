package ru.vsu.gorshkov.ast;

import java.util.Map;

/**
 * узел-число, просто хранит значение.
 */
public class NumberNode implements Node {

    private final double value;

    public NumberNode(double value) {
        this.value = value;
    }

    @Override
    public double eval(Map<String, Double> variables) {
        return value;
    }
}
