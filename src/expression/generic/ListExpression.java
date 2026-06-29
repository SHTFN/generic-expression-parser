package expression.generic;

import java.util.List;

public interface ListExpression<T> {
    T evaluate(List<T> list);
}
