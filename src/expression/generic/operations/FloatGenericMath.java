package expression.generic.operations;

import expression.exceptions.DivisionByZeroException;
import expression.exceptions.EvaluateException;

public class FloatGenericMath implements GenericMath<Float> {
    @Override
    public Float add(Float a, Float b) throws EvaluateException {
        return a + b;
    }

    @Override
    public Float subtract(Float a, Float b) throws EvaluateException {
        return a - b;
    }

    @Override
    public Float multiply(Float a, Float b) throws EvaluateException {
        return a * b;
    }

    @Override
    public Float divide(Float a, Float b) throws EvaluateException {
        return a / b;
    }

    @Override
    public Float negate(Float a) throws EvaluateException {
        return -a;
    }

    @Override
    public Float parse(String string) throws EvaluateException {
        return Float.parseFloat(string);
    }

    @Override
    public Float fromInt(int value) {
        return (float) value;
    }
}
