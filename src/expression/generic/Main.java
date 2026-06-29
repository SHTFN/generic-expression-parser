package expression.generic;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println(Arrays.toString(args));
            System.out.println("Invalid arguments");
            System.out.println("Must be: <mode> <expression>");
            return;
        }

        String mode = args[0];
        String expression = args[1];

        GenericTabulator tabulator = new GenericTabulator();

        try {
            Object[][][] result = tabulator.tabulate(mode, expression, -2, 2, -2, 2, -2, 2);
            for (int i = 0; i < result.length; i++) {
                for (int j = 0; j < result[0].length; j++) {
                    for (int k = 0; k < result[0][0].length; k++) {
                        System.out.println(String.format("x=%s; y=%s; z=%s: ", -2 + i, -2 + j, -2 + k) + result[i][j][k]);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
