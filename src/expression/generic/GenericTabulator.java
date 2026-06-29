package expression.generic;

import expression.exceptions.EvaluateException;
import expression.generic.operations.*;

import java.util.Map;

public class GenericTabulator implements Tabulator {
    private static final Map<String, GenericMath<?>> MATH_MAP = Map.of(
            "i", new IntegerGenericMath(),
            "d", new DoubleGenericMath(),
            "bi", new BigIntegerGenericMath(),
            "u", new IntGenericMath(),
            "f", new FloatGenericMath(),
            "s", new ShortGenericMath()
    );

    @Override
    public Object[][][] tabulate(String mode, String expression, int x1, int x2, int y1, int y2, int z1, int z2) throws Exception {
        GenericMath<?> math = MATH_MAP.get(mode);
        if (math == null) {
            throw new IllegalArgumentException("Invalid mode: " + mode + ". " +
                    "Must be:\n" +
                    "* `i` for Integer with overflow check\n" +
                    "* `d` for Double\n" +
                    "* `bi` for BigInteger\n" +
                    "* `u` for Integer without overflow check\n" +
                    "* `f` for Float\n" +
                    "* `s` for Short");
        }

        return tabulateGeneric(math, expression, x1, x2, y1, y2, z1, z2);
    }

    private <T> Object[][][] tabulateGeneric(GenericMath<T> math, String expression, int x1, int x2, int y1, int y2, int z1, int z2) {
        GenericExpressionParser<T> parser = new GenericExpressionParser<>(math);

        int dx = x2 - x1 + 1;
        int dy = y2 - y1 + 1;
        int dz = z2 - z1 + 1;
        Object[][][] result = new Object[dx][dy][dz];

        try {
            IExpression<T> expr = parser.parse(expression);

            for (int i = 0; i < dx; i++) {
                T x = math.fromInt(x1 + i);
                for (int j = 0; j < dy; j++) {
                    T y = math.fromInt(y1 + j);
                    for (int k = 0; k < dz; k++) {
                        T z = math.fromInt(z1 + k);
                        try {
                            result[i][j][k] = expr.evaluate(x, y, z);
                        } catch (EvaluateException e) {
                            result[i][j][k] = null;
                        }
                    }
                }
            }
            return result;
        } catch (EvaluateException e) {
            System.err.println("---------");
            System.err.println(math.getClass());
            System.err.println(e.getMessage());
            System.err.println("---------");
        }

        return result;
    }
}

