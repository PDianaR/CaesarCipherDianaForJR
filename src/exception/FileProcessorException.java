package exception;

public class FileProcessorException extends RuntimeException {
    public FileProcessorException(String message) {
        super(message);
    }

    public FileProcessorException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
