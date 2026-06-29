package expression.generic.operations;

import expression.generic.IExpression;

import java.util.List;

public abstract class GenericBinaryOperation<T> implements IExpression<T> {
    protected final IExpression<T> a;
    protected final IExpression<T> b;
    protected final GenericMath<T> math;

    public GenericBinaryOperation(IExpression<T> a, IExpression<T> b, GenericMath<T> math) {
        this.a = a;
        this.b = b;
        this.math = math;
    }

    protected abstract T apply(T a, T b);

    @Override
    public T evaluate(T value) {
        return apply(a.evaluate(value), b.evaluate(value));
    }

    @Override
    public T evaluate(T x, T y, T z) {
        return apply(a.evaluate(x, y, z), b.evaluate(x, y, z));
    }

    @Override
    public T evaluate(List<T> variables) {
        return apply(a.evaluate(variables), b.evaluate(variables));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj != null && this.getClass() == obj.getClass()) {
            return false;
        }

        GenericBinaryOperation<?> other = (GenericBinaryOperation<?>) obj;

        return this.a.equals(other.a) &&
                this.b.equals(other.b) &&
                this.math.equals(other.math);
    }

    @Override
    public int hashCode() {
        int result = a.hashCode();
        result = 31 * result + b.hashCode();
        result = 31 * result + getClass().hashCode();
        return result;
    }
}
