package expression.generic.operations;

import expression.exceptions.DivisionByZeroException;
import expression.exceptions.EvaluateException;

public class DoubleGenericMath implements GenericMath<Double> {
    public Double add(Double a, Double b) throws EvaluateException {
        return a + b;
    }

    @Override
    public Double subtract(Double a, Double b) throws EvaluateException {
        return a - b;
    }

    @Override
    public Double multiply(Double a, Double b) throws EvaluateException {
        return a * b;
    }

    @Override
    public Double divide(Double a, Double b) throws EvaluateException{
        return a / b;
    }

    @Override
    public Double negate(Double a) throws EvaluateException {
        return -a;
    }

    @Override
    public Double parse(String string) throws EvaluateException {
        return Double.parseDouble(string);
    }

    @Override
    public Double fromInt(int value) {
        return (double) value;
    }
}
