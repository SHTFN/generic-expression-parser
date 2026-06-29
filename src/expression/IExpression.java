package expression;

public interface IExpression extends ListExpression {
    int evaluate(int value);

    int evaluate(int x, int y, int z);
}
