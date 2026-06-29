package expression.exceptions;

public class MissingParenthesisException extends ParsingException {
    public MissingParenthesisException(char message, char expected, int pos) {
        super("Expected `" + message + "`, but found `" + expected + "` at position " + pos);
    }

    public MissingParenthesisException(String message) {
        super(message);
    }
}
