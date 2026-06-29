package expression.exceptions;

import expression.IExpression;

public class CheckedAdd extends CheckedBinaryOperation {
    public CheckedAdd(IExpression a, IExpression b) {
        super(a, b, "+");
    }

    @Override
    protected int apply(int a, int b) {
        if (a > 0 && b > 0 && a > Integer.MAX_VALUE - b) throw new OverflowException("a + b > Integer.MAX_VALUE");
        if (a < 0 && b < 0 && a < Integer.MIN_VALUE - b) throw new OverflowException("a + b < Integer.MIN_VALUE");

        return a + b;
    }
}
