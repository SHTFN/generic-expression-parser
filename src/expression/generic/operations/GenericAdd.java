package expression.generic.operations;

import expression.generic.IExpression;

import java.util.List;

public class GenericAdd<T> extends GenericBinaryOperation<T> {
    public GenericAdd(IExpression<T> a, IExpression<T> b, GenericMath<T> math) {
        super(a, b, math);
    }

    @Override
    protected T apply(T a, T b) {
        return math.add(a, b);
    }
}
