package expression.generic;

import java.util.List;
import java.util.Objects;

public class GenericConst<T> implements IExpression<T> {
    private final T value;

    public GenericConst(T value){
        this.value = value;
    }

    @Override
    public T evaluate(T value) {
        return value;
    }

    @Override
    public T evaluate(List<T> variables) {
        return value;
    }

    @Override
    public T evaluate(T x, T y, T z) {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj == null || obj.getClass() != GenericConst.class) {
            return false;
        }

        GenericConst<?> other = (GenericConst<?>) obj;

        return Objects.equals(this.value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
