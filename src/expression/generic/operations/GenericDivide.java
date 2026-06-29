package expression.generic.operations;

import expression.generic.IExpression;

import java.util.List;

public class GenericDivide<T> extends GenericBinaryOperation<T> {
    public GenericDivide(IExpression<T> a, IExpression<T> b, GenericMath<T> math) {
        super(a, b, math);
    }

    @Override
    protected T apply(T a, T b) {
        return math.divide(a, b);
    }
}
