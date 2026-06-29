package expression.exceptions;

public class MissingArgumentException extends ParsingException {
    public  MissingArgumentException(String message, int pos) {
        super("Missing argument for `" + message + "` operator at position " + pos);
    }

    public MissingArgumentException(char message, int pos) {
        super("Missing argument for `" + message + "` operator at position " + pos);
    }
}
