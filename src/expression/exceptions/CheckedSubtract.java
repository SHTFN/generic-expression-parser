package expression.exceptions;

import expression.IExpression;

public class CheckedSubtract extends CheckedBinaryOperation {
    public CheckedSubtract(IExpression a, IExpression b) {
        super(a, b, "-");
    }

    @Override
    protected int apply(int a, int b) {
        if (a >= 0 && b < 0 && a > Integer.MAX_VALUE + b) throw new OverflowException(
                String.format("%s - %s > Integer.MAX_VALUE", a, b)
        );

        if (a < 0 && b >= 0 && a < Integer.MIN_VALUE + b) throw new OverflowException(
                String.format("%s - %s < Integer.MIN_VALUE", a, b)
        );

        return a - b;
    }
}
