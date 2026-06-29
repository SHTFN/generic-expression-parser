package expression.exceptions;

import expression.IExpression;

public class CheckedMultiply extends CheckedBinaryOperation {
    public CheckedMultiply(IExpression a, IExpression b) {
        super(a, b, "*");
    }

    @Override
    protected int apply(int a, int b) {
        if (a > 0) {
            if (b > 0 && a > Integer.MAX_VALUE / b) throw new OverflowException(
                    String.format("%s * %s > Integer.MAX_VALUE", a, b)
            );
            if (b < 0 && b < Integer.MIN_VALUE / a) throw new OverflowException(
                    String.format("%s * %s < Integer.MIN_VALUE", a, b)
            );
        } else if (a < 0) {
            if (b > 0 && a < Integer.MIN_VALUE / b) throw new OverflowException(
                    String.format("%s * %s < Integer.MIN_VALUE", a, b)
            );
            if (b < 0 && a < Integer.MAX_VALUE / b) throw new OverflowException(
                    String.format("%s * %s > Integer.MAX_VALUE", a, b)
            );
        }

        return a * b;
    }
}
