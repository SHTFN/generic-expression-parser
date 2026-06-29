package expression.generic.operations;

import expression.generic.IExpression;

import java.util.List;

public class GenericNegate<T> implements IExpression<T> {
    private final IExpression<T> value;
    private final GenericMath<T> math;

    public GenericNegate(IExpression<T> value, GenericMath<T> math) {
        this.value = value;
        this.math = math;
    }

    @Override
    public T evaluate(T x) {
        return math.negate(value.evaluate(x));
    }

    @Override
    public T evaluate(List<T> list) {
        return math.negate(value.evaluate(list));
    }

    @Override
    public T evaluate(T x, T y, T z) {
        return math.negate(value.evaluate(x, y, z));
    }
}
