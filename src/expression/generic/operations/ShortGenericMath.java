package expression.generic.operations;

import expression.exceptions.DivisionByZeroException;

public class ShortGenericMath implements GenericMath<Short> {
    @Override
    public Short add(Short a, Short b) {
        return (short) (a + b);
    }

    @Override
    public Short subtract(Short a, Short b) {
        return (short) (a - b);
    }

    @Override
    public Short multiply(Short a, Short b) {
        return (short) (a * b);
    }

    @Override
    public Short divide(Short a, Short b) {
        if (b == 0) {
            throw new DivisionByZeroException();
        }
        return (short) (a / b);
    }

    @Override
    public Short negate(Short a) {
        return (short) (-a);
    }

    @Override
    public Short parse(String string) {
        int value = Integer.parseInt(string);
        return (short) value;
    }

    @Override
    public Short fromInt(int value) {
        return (short) value;
    }
}
