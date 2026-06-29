package expression.generic.operations;

import expression.exceptions.DivisionByZeroException;
import expression.exceptions.EvaluateException;

public class IntGenericMath implements GenericMath<Integer> {

    @Override
    public Integer add(Integer a, Integer b) throws EvaluateException {
        return a + b;
    }

    @Override
    public Integer subtract(Integer a, Integer b) throws EvaluateException {
        return a - b;
    }

    @Override
    public Integer multiply(Integer a, Integer b) throws EvaluateException {
        return a * b;
    }

    @Override
    public Integer divide(Integer a, Integer b) throws EvaluateException {
        if (b == 0) {
            throw new DivisionByZeroException();
        }
        return a / b;
    }

    @Override
    public Integer negate(Integer a) throws EvaluateException {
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
