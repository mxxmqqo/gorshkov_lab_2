package ru.vsu.gorshkov.ast;

import java.util.Map;

/**
 * базовый интерфейс узла синтаксического дерева.
 * каждый узел умеет посчитать своё значение по набору переменных.
 */
public interface Node {
    double eval(Map<String, Double> variables);
}
