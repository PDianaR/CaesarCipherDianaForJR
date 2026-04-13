package exception;

public class AlphabetsException extends RuntimeException {
    public AlphabetsException(String message) {
        super(message);
    }

    public AlphabetsException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
