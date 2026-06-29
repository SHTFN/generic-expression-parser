package expression.exceptions;

public class InvalidNumberException extends ParsingException {
    public InvalidNumberException(String message) {
        super("Invalid number format: " + message);
    }
}
