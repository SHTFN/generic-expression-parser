package expression.exceptions;

import expression.IExpression;

import java.util.List;

public class CheckedAbs implements IExpression {
    private final IExpression expression;

    public CheckedAbs(IExpression expression) {
        this.expression = expression;
    }

    @Override
    public int evaluate(int v) {
        int result = expression.evaluate(v);
        if (result == Integer.MIN_VALUE) throw new OverflowException("Can not take abs Integer.MIN_VALUE");
        if (result >= 0) {
            return result;
        } else {
            return -result;
        }
    }

    @Override
    public int evaluate(int x, int y, int z) {
        int result = expression.evaluate(x, y, z);
        if (result == Integer.MIN_VALUE) throw new OverflowException("Can not take abs Integer.MIN_VALUE");
        if (result >= 0) {
            return result;
        } else {
            return -result;
        }
    }

    @Override
    public int evaluate(List<Integer> variables) {
        int result = expression.evaluate(variables);
        if (result == Integer.MIN_VALUE) throw new OverflowException("Can not take abs Integer.MIN_VALUE");
        if (result >= 0) {
            return result;
        } else {
            return -result;
        }
    }

    @Override
    public String toString() {
        return "‖" + expression.toString() + "‖";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj instanceof CheckedAbs other) {
            return this.expression == other.expression;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return expression.hashCode();
    }
}
