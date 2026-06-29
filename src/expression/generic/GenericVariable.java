package expression.generic;

import java.util.List;
import java.util.Objects;

public class GenericVariable<T> implements IExpression<T> {
    private String name = "";
    private int index;

    public GenericVariable(String variableLetter) {
        this.name = variableLetter;
        this.index = extractIndex(variableLetter);
    }

    public GenericVariable(int index) {
        this.name = "$" + index;
        this.index = index;
    }

    private int extractIndex(String variableNumber) {
        if (name.startsWith("$")) {
            try {
                return Integer.parseInt(name.substring(1));
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        return -1;
    }

    @Override
    public T evaluate(T value) {
        if (name.startsWith("$")) {
            throw new UnsupportedOperationException("Cannot evaluate indexed variable with single value");
        }

        return value;
    }

    @Override
    public T evaluate(List<T> variables) {
        return variables.get(index);
    }

    @Override
    public T evaluate(T x, T y, T z) {
        switch (name) {
            case "x" -> {return x;}
            case "y" -> {return y;}
            case "z" -> {return z;}
            default -> throw new IllegalArgumentException("Unknown variable");
        }
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj == null || obj.getClass() != GenericVariable.class) {
            return false;
        }

        GenericVariable<?> other = (GenericVariable<?>) obj;

        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
