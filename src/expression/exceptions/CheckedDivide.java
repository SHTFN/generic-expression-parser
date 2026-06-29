package expression.exceptions;

import expression.IExpression;

public class CheckedDivide extends CheckedBinaryOperation {
    public CheckedDivide(IExpression a, IExpression b) {
        super(a, b, "/");
    }

    @Override
    public int apply(int a, int b) {
        if (b == 0) throw new DivisionByZeroException();
        if (a == Integer.MIN_VALUE && b == -1) throw new OverflowException(
                String.format("%s / %s > Integer.MAX_VALUE", a, b)
        );

        return a / b;
    }
}
