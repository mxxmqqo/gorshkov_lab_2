package ru.vsu.gorshkov;

import ru.vsu.gorshkov.ast.BinaryOpNode;
import ru.vsu.gorshkov.ast.FunctionNode;
import ru.vsu.gorshkov.ast.Node;
import ru.vsu.gorshkov.ast.NumberNode;
import ru.vsu.gorshkov.ast.UnaryOpNode;
import ru.vsu.gorshkov.ast.VariableNode;

import java.util.ArrayList;
import java.util.List;

/**
 * синтаксический анализатор методом рекурсивного спуска.
 * строит дерево выражения из списка токенов.
 * грамматика:
 *   expr   = term (('+'|'-') term)*
 *   term   = factor (('*'|'/') factor)*
 *   factor = unary ('^' factor)?
 *   unary  = ('+'|'-') unary | primary
 *   primary = NUMBER | IDENT | IDENT '(' args ')' | '(' expr ')'
 */
public class Parser {

    private final List<Token> tokens;
    private int pos;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
        this.pos = 0;
    }

    /** разбирает всё выражение и проверяет, что токены закончились. */
    public Node parse() {
        Node result = parseExpression();
        if (current().getType() != TokenType.EOF) {
            throw new CalcException("лишний символ '" + current().getText() + "' на позиции " + current().getPosition());
        }
        return result;
    }

    private Node parseExpression() {
        Node left = parseTerm();
        while (current().getType() == TokenType.PLUS || current().getType() == TokenType.MINUS) {
            char op = current().getType() == TokenType.PLUS ? '+' : '-';
            advance();
            Node right = parseTerm();
            left = new BinaryOpNode(op, left, right);
        }
        return left;
    }

    private Node parseTerm() {
        Node left = parseFactor();
        while (current().getType() == TokenType.MUL || current().getType() == TokenType.DIV) {
            char op = current().getType() == TokenType.MUL ? '*' : '/';
            advance();
            Node right = parseFactor();
            left = new BinaryOpNode(op, left, right);
        }
        return left;
    }

    /** степень правоассоциативна, поэтому справа снова factor. */
    private Node parseFactor() {
        Node base = parseUnary();
        if (current().getType() == TokenType.POW) {
            advance();
            Node exp = parseFactor();
            return new BinaryOpNode('^', base, exp);
        }
        return base;
    }

    private Node parseUnary() {
        if (current().getType() == TokenType.PLUS) {
            advance();
            return new UnaryOpNode('+', parseUnary());
        }
        if (current().getType() == TokenType.MINUS) {
            advance();
            return new UnaryOpNode('-', parseUnary());
        }
        return parsePrimary();
    }

    private Node parsePrimary() {
        Token t = current();

        if (t.getType() == TokenType.NUMBER) {
            advance();
            try {
                return new NumberNode(Double.parseDouble(t.getText()));
            } catch (NumberFormatException e) {
                throw new CalcException("некорректное число '" + t.getText() + "'");
            }
        }

        if (t.getType() == TokenType.IDENTIFIER) {
            advance();
            // если дальше скобка, значит это вызов функции
            if (current().getType() == TokenType.LPAREN) {
                advance();
                List<Node> args = new ArrayList<>();
                if (current().getType() != TokenType.RPAREN) {
                    args.add(parseExpression());
                    while (current().getType() == TokenType.COMMA) {
                        advance();
                        args.add(parseExpression());
                    }
                }
                expect(TokenType.RPAREN, "ожидалась ')'");
                return new FunctionNode(t.getText(), args);
            }
            return new VariableNode(t.getText());
        }

        if (t.getType() == TokenType.LPAREN) {
            advance();
            Node inner = parseExpression();
            expect(TokenType.RPAREN, "ожидалась ')'");
            return inner;
        }

        if (t.getType() == TokenType.EOF) {
            throw new CalcException("неожиданный конец выражения");
        }

        throw new CalcException("неожиданный символ '" + t.getText() + "' на позиции " + t.getPosition());
    }

    private Token current() {
        return tokens.get(pos);
    }

    private void advance() {
        if (pos < tokens.size() - 1) {
            pos++;
        }
    }

    private void expect(TokenType type, String message) {
        if (current().getType() != type) {
            throw new CalcException(message + ", но получено '" + current().getText() + "'");
        }
        advance();
    }
}
