package expression.exceptions;

public class IllegalSymbolException extends ParsingException {
    public IllegalSymbolException(String message, char symbol, int pos) {
        super("Expected " + message + ". Actually: `" + symbol + "` at position " + pos);
    }

    public IllegalSymbolException(String message, int pos) {
        super("Unexpected symbol: `" + message + "` at position " + pos);
    }

    public IllegalSymbolException(char symbol, int pos) {
        super("Unexpected symbol: `" + symbol + "` at position " + pos);
    }
}