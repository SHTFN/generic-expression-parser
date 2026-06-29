package expression.generic.operations;

import expression.exceptions.DivisionByZeroException;
import expression.exceptions.EvaluateException;

import java.math.BigInteger;

public class BigIntegerGenericMath implements GenericMath<BigInteger> {

    @Override
    public BigInteger add(BigInteger a, BigInteger b) throws EvaluateException {
        return a.add(b);
    }

    @Override
    public BigInteger subtract(BigInteger a, BigInteger b) throws EvaluateException {
        return a.subtract(b);
    }

    @Override
    public BigInteger multiply(BigInteger a, BigInteger b) throws EvaluateException {
        return a.multiply(b);
    }

    @Override
    public BigInteger divide(BigInteger a, BigInteger b) throws EvaluateException {
        if (b.equals(BigInteger.ZERO)) {
            throw new DivisionByZeroException();
        }
        return a.divide(b);
    }

    @Override
    public BigInteger negate(BigInteger a) {
        return a.negate();
    }

    @Override
    public BigInteger parse(String string) {
        return new BigInteger(string);
    }

    @Override
    public BigInteger fromInt(int value) {
        return BigInteger.valueOf(value);
    }
}
