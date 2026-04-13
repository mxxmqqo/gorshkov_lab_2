package ru.vsu.gorshkov;

import ru.vsu.gorshkov.ast.Node;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * точка входа в программу.
 * читает выражение, собирает переменные, запрашивает их значения и печатает результат.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Evaluator evaluator = new Evaluator();

        System.out.println("калькулятор выражений, лабораторная работа 2");
        System.out.println("поддерживаются числа, операции + - * / ^, скобки, переменные и функции");
        System.out.println("функции: sin, cos, tan, sqrt, abs, exp, ln, log, pow");
        System.out.print("введите выражение: ");

        if (!scanner.hasNextLine()) {
            System.out.println("пустой ввод");
            return;
        }
        String expression = scanner.nextLine();

        try {
            // сначала строим дерево, потом ищем переменные
            Node tree = evaluator.parse(expression);
            Set<String> variables = evaluator.collectVariables(tree);

            Map<String, Double> values = new HashMap<>();
            for (String name : variables) {
                values.put(name, readVariable(scanner, name));
            }

            double result = tree.eval(values);
            System.out.println("результат: " + format(result));
        } catch (CalcException e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }

    /** читает значение одной переменной, повторяя запрос при ошибке ввода. */
    private static double readVariable(Scanner scanner, String name) {
        while (true) {
            System.out.print("введите значение переменной " + name + " = ");
            if (!scanner.hasNextLine()) {
                throw new CalcException("нет значения для переменной " + name);
            }
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("не число, попробуйте ещё раз");
            }
        }
    }

    /** убирает хвостовой ноль у целых результатов, чтобы вывод был аккуратнее. */
    private static String format(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return Long.toString((long) value);
        }
        return Double.toString(value);
    }
}
