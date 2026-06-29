package expression.generic.operations;

import expression.exceptions.EvaluateException;

public interface GenericMath<T> {
    T add(T a, T b) throws EvaluateException;
    T subtract(T a, T b) throws EvaluateException;
    T multiply(T a, T b) throws EvaluateException;
    T divide(T a, T b) throws EvaluateException;
    T negate(T a) throws EvaluateException;
    T parse(String string) throws EvaluateException;
    T fromInt(int value);
}
