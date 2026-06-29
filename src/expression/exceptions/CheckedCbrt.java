package expression.exceptions;

import expression.IExpression;

import java.util.List;

public class CheckedCbrt implements IExpression {
    private final IExpression expression;

    public CheckedCbrt(IExpression expression) {
        this.expression = expression;
    }

    private int evaluateCbrt(int v) {
        if (v == 0) return 0;

        if (v == Integer.MIN_VALUE) {
            return -1290;
        }

        boolean negative = v < 0;
        int n = negative ? -v : v;

        int left = 0;
        int right = n < 46341 ? n + 1 : 46341;

        while (right - left > 1) {
            int mid = (left + right) / 2;

            if (mid > 1290 && mid * mid > Integer.MAX_VALUE / mid) {
                right = mid;
                continue;
            }

            int cube = mid * mid * mid;

            if (cube <= n) {
                left = mid;
            } else {
                right = mid;
            }
        }

        int result = left;
        return negative ? -result : result;
    }

    @Override
    public int evaluate(int v) {
        return evaluateCbrt(expression.evaluate(v));
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return evaluateCbrt(expression.evaluate(x, y, z));
    }

    @Override
    public int evaluate(List<Integer> variables) {
        return evaluateCbrt(expression.evaluate(variables));
    }

    @Override
    public String toString() {
        return "∛(" + expression.toString() + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CheckedCbrt that = (CheckedCbrt) obj;
        return expression.equals(that.expression);
    }

    @Override
    public int hashCode() {
        return expression.hashCode();
    }
}
