package expression.exceptions;

import expression.IExpression;
import expression.parser.ExpressionParser;

public class Main {
    public static void main(String[] args) {
        String str = "1000000*x*x*x*x*x/(x-1)";

        try {
            IExpression expr = ExpressionParser.parse(str);

            System.out.println("x\t\tf");
            for (int i = 0; i <= 10; i++) {
                try {
                    int f = expr.evaluate(i);
                    System.out.println(i + "\t\t" + f);
                } catch (OverflowException e) {
                    System.out.println(i + "\t\toverflow");
                } catch (DivisionByZeroException e) {
                    System.out.println(i + "\t\tdivision by zero");
                } catch (EvaluateException e) {
                    System.out.println(i + "\t\t" + e.getMessage());
                }
            }
        } catch (ExpressionException e) {
            System.out.println(e.getMessage());
        }
    }
}
