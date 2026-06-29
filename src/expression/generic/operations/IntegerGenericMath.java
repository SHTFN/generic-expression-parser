package expression.generic.operations;

import expression.exceptions.DivisionByZeroException;
import expression.exceptions.EvaluateException;
import expression.exceptions.OverflowException;

public class IntegerGenericMath implements GenericMath<Integer> {

    @Override
    public Integer add(Integer a, Integer b) throws EvaluateException {
        if (a > 0 && b > 0 && a > Integer.MAX_VALUE - b) throw new OverflowException("a + b > Integer.MAX_VALUE");
        if (a < 0 && b < 0 && a < Integer.MIN_VALUE - b) throw new OverflowException("a + b < Integer.MIN_VALUE");

        return a + b;
    }

    @Override
    public Integer subtract(Integer a, Integer b) throws EvaluateException {
        if (a >= 0 && b < 0 && a > Integer.MAX_VALUE + b) throw new OverflowException(
                String.format("%s - %s > Integer.MAX_VALUE", a, b)
        );

        if (a < 0 && b >= 0 && a < Integer.MIN_VALUE + b) throw new OverflowException(
                String.format("%s - %s < Integer.MIN_VALUE", a, b)
        );

        return a - b;
    }

    @Override
    public Integer multiply(Integer a, Integer b) throws EvaluateException {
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

    @Override
    public Integer divide(Integer a, Integer b) throws EvaluateException {
        if (b == 0) throw new DivisionByZeroException();
        if (a == Integer.MIN_VALUE && b == -1) throw new OverflowException(
                String.format("%s / %s > Integer.MAX_VALUE", a, b)
        );

        return a / b;
    }

    @Override
    public Integer negate(Integer a) throws EvaluateException {
        if (a == Integer.MIN_VALUE) throw new OverflowException("Can not Negate Integer.MIN_VALUE");

        return -a;
    }

    @Override
    public Integer parse(String string) throws EvaluateException {
        return Integer.parseInt(string);
    }

    @Override
    public Integer fromInt(int value) {
        return value;
    }
}
