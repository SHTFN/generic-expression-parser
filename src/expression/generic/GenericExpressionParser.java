package expression.generic;

import expression.generic.operations.*;
import expression.parser.BaseParser;
import expression.parser.CharSource;
import expression.parser.StringSource;
import expression.exceptions.*;

import java.util.List;

public class GenericExpressionParser<T> {
    private final GenericMath<T> math;

    public GenericExpressionParser(GenericMath<T> math) {
        this.math = math;
    }

    public IExpression<T> parse(String expression, final List<String> variables) {
        return new Parser<>(math, new StringSource(expression)).parseExpression();
    }

    public IExpression<T> parse(String expression) {
        return new Parser<>(math, new StringSource(expression)).parseExpression();
    }

    private static final class Parser<T> extends BaseParser {
        private final GenericMath<T> math;
        private int bracketBalance = 0;

        public Parser(GenericMath<T> math, final CharSource source) {
            super(source);
            this.math = math;
        }

        public IExpression<T> parseExpression() {
            final IExpression<T> result = parseAddSub();
            skipWhitespace();

            if (bracketBalance > 0) {
                throw new MissingParenthesisException("Unclosed parenthesis at end");
            }

            if (!eof() && peek() == ')') {
                throw new MissingParenthesisException("Unexpected closing bracket at position: " + getPos());
            }

            if (eof()) {
                return result;
            }

            throw new ParsingException("End of expression expected at position " + getPos() + ". Found: " + peek());
        }

        private IExpression<T> parseAddSub() {
            IExpression<T> a = parseMultDiv();

            while (true) {
                skipWhitespace();
                if (take('+')) {
                    if (endOfExpression()) throw new MissingArgumentException('+', getPos());
                    IExpression<T> b = parseMultDiv();
                    a = new GenericAdd<>(a, b, math);
                } else if (take('-')) {
                    if (endOfExpression()) throw new MissingArgumentException('-', getPos());
                    IExpression<T> b = parseMultDiv();
                    a = new GenericSubtract<>(a, b, math);
                } else {
                    break;
                }
            }

            return a;
        }

        private IExpression<T> parseMultDiv() {
            IExpression<T> a = parseUnary();

            while (true) {
                skipWhitespace();
                if (take('*')) {
                    if (endOfExpression()) throw new MissingArgumentException('*', getPos());
                    IExpression<T> b = parseUnary();
                    a = new GenericMultiply<>(a, b, math);
                } else if (take('/')) {
                    if (endOfExpression()) throw new MissingArgumentException('/', getPos());
                    IExpression<T> b = parseUnary();
                    a = new GenericDivide<>(a, b, math);
                } else {
                    break;
                }
            }

            return a;
        }

        private IExpression<T> parseUnary() {
            skipWhitespace();

            if (eof()) throw new MissingArgumentException("expression", getPos());

            if (take('-')) {
                if (between('0', '9')) {
                    return parseConst("-");
                }

                if (endOfExpression()) {
                    throw new MissingArgumentException('-', getPos());
                }
                return new GenericNegate<>(parseUnary(), math);
            }

            return parsePrimary();
        }

        private IExpression<T> parsePrimary() {
            skipWhitespace();

            if (take('(')) {
                bracketBalance++;
                IExpression<T> exp = parseAddSub();
                skipWhitespace();
                if (!take(')')) {
                    if (eof()) {
                        throw new MissingParenthesisException("Unclosed parenthesis at position " + getPos());
                    } else {
                        throw new MissingParenthesisException(')', peek(), getPos());
                    }
                }
                bracketBalance--;

                return exp;
            }

            if (take('$')) {
                return parseVariable("$");
            }

            if (test('x') || test('y') || test('z')) {
                return parseVariable(String.valueOf(take()));
            }

            if (between('0', '9')) {
                return parseConst("");
            }

            if (peek() == ')') {
                if (bracketBalance > 0) {
                    throw new MissingParenthesisException("Missing argument before closing parenthesis at position " +
                            getPos());
                } else {
                    throw new MissingParenthesisException("Unexpected closing parenthesis at position " +
                            getPos());
                }
            }

            throw new IllegalSymbolException("const, variable or `(`", peek(), getPos());
        }

        private IExpression<T> parseConst(String prefix) {
            StringBuilder sb = new StringBuilder(prefix);
            takeInteger(sb);

            try {
                T value = math.parse(sb.toString());
                return new GenericConst<T>(value);
            } catch (NumberFormatException e) {
                throw new OverflowException("Illegal number: " + sb);
            }
        }

        private IExpression<T> parseVariable(String prefix) {
            StringBuilder sb = new StringBuilder(prefix);

            if ((prefix.equals("x")) || (prefix.equals("y")) || (prefix.equals("z"))) {
                return new GenericVariable<T>(sb.toString());
            } else if (prefix.equals("$")) {
                if (between('0', '9')) {
                    takeDigits(sb);
                    return new GenericVariable<T>(sb.toString());
                } else {
                    throw new IllegalSymbolException("digits after `$`", peek());
                }
            }

            throw new IllegalSymbolException(peek(), getPos());
        }

        private void takeInteger(final StringBuilder sb) {
            if (take('-')) {
                sb.append('-');
            }
            if (take('0')) {
                sb.append('0');
            } else if (between('1', '9')) {
                takeDigits(sb);
            } else {
                if (sb.toString().equals("-")) {
                    throw new MissingArgumentException("digit after unary `-`", getPos());
                }
                throw new InvalidNumberException("Invalid number: " + sb.toString());
            }
        }

        private void takeDigits(final StringBuilder sb) {
            while (between('0', '9')) {
                sb.append(take());
            }
        }

        private void skipWhitespace() {
            while (Character.isWhitespace(peek())) {
                take();
            }
        }

        private boolean endOfExpression() {
            skipWhitespace();
            if (eof()) return true;
            char next = peek();
            if (next == ')') {
                return bracketBalance > 0;
            }
            return next == '+' || next == '*' || next == '/';
        }
    }
}