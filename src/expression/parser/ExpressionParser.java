package expression.parser;

import expression.Const;
import expression.IExpression;
import expression.Variable;
import expression.exceptions.*;

import java.util.List;

public class ExpressionParser implements ListParser {
    public static IExpression parse(final String source) {
        return parse(new StringSource(source));
    }

    public static IExpression parse(final CharSource source) {
        return new Parser(source).parseExpression();
    }

    @Override
    public IExpression parse(final String expression, final List<String> variables) {
        return parse(new StringSource(expression));
    }

    private static final class Parser extends BaseParser {
        private int bracketBalance = 0;

        public Parser(final CharSource source) {
            super(source);
        }

        public IExpression parseExpression() {
            final IExpression result = parseAddSub();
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

        private IExpression parseAddSub() {
            IExpression a = parseMultDiv();

            while (true) {
                skipWhitespace();
                if (take('+')) {
                    if (endOfExpression()) throw new MissingArgumentException('+', getPos());
                    IExpression b = parseMultDiv();
                    a = new CheckedAdd(a, b);
                } else if (take('-')) {
                    if (endOfExpression()) throw new MissingArgumentException('-', getPos());
                    IExpression b = parseMultDiv();
                    a = new CheckedSubtract(a, b);
                } else {
                    break;
                }
            }

            return a;
        }

        private IExpression parseMultDiv() {
            IExpression a = parseUnary();

            while (true) {
                skipWhitespace();
                if (take('*')) {
                    if (endOfExpression()) throw new MissingArgumentException('*', getPos());
                    IExpression b = parseUnary();
                    a = new CheckedMultiply(a, b);
                } else if (take('/')) {
                    if (endOfExpression()) throw new MissingArgumentException('/', getPos());
                    IExpression b = parseUnary();
                    a = new CheckedDivide(a, b);
                } else {
                    break;
                }
            }

            return a;
        }

        private IExpression parseUnary() {
            skipWhitespace();

            if (eof()) throw new MissingArgumentException("expression", getPos());

            if (take('-')) {
                if (between('0', '9')) {
                    return parseConst("-");
                }

                if (endOfExpression()) {
                    throw new MissingArgumentException('-', getPos());
                }

                return new CheckedNegate(parseUnary());
            }

            if (take('∛')) {
                if (endOfExpression()) {
                    throw new MissingArgumentException('∛', getPos());
                }

                return new CheckedCbrt(parseUnary());
            }

            return parsePrimary();
        }

        private IExpression parsePrimary() {
            skipWhitespace();

            if (take('(')) {
                IExpression exp = parseAddSub();
                skipWhitespace();
                if (!take(')')) {
                    bracketBalance--;
                    if (eof()) {
                        throw new MissingParenthesisException("Unclosed parenthesis at position " + getPos());
                    } else {
                        throw new MissingParenthesisException(')', peek(), getPos());
                    }
                }
                bracketBalance--;

                return exp;
            }

            if (take('‖')) {
                IExpression exp = parseAddSub();
                skipWhitespace();
                if (!take('‖')) {
                    if (eof()) {
                        throw new MissingParenthesisException("Unclosed module at position " + getPos());
                    } else {
                        throw new MissingParenthesisException('‖', peek(), getPos());
                    }
                }

                return new CheckedAbs(exp);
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

        private IExpression parseConst(String prefix) {
            StringBuilder sb = new StringBuilder(prefix);
            takeInteger(sb);

            try {
                int value = Integer.parseInt(sb.toString());
                return new Const(value);
            } catch (NumberFormatException e) {
                throw new OverflowException("Illegal number: " + sb);
            }
        }

        private IExpression parseVariable(String prefix) {
            StringBuilder sb = new StringBuilder(prefix);

            if ((prefix.equals("x")) || (prefix.equals("y")) || (prefix.equals("z"))) {
                return new Variable(sb.toString());
            } else if (prefix.equals("$")) {
                if (between('0', '9')) {
                    takeDigits(sb);
                    return new Variable(sb.toString());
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