package ru.vsu.gorshkov.ast;

import java.util.Map;

/**
 * базовый интерфейс узла синтаксического дерева.
 * каждый узел умеет посчитать своё значение по набору переменных.
 */
public interface Node {

    /**
     * вычисляет значение узла.
     *
     * @param variables значения переменных по именам
     * @return численный результат
     */
    double eval(Map<String, Double> variables);
}
