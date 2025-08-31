package se.ifmo.client.net.exception;

/**
 * Exception which tells that some sort of entity was used twice, though it's disposable.
 */
public class SingleUseException extends IllegalStateException {
    /**
     * Constructs an ArithmeticException with no detail message.
     */
    public SingleUseException() {
        super();
    }

    /**
     * Constructs an IllegalStateException with the specified detail message. A detail message is a String that describes this particular exception.
     *
     * @param s the String that contains a detailed message.
     */
    public SingleUseException(String s) {
        super(s);
    }

    /**
     * Constructs a new exception with the specified detail message and cause.
     * Note that the detail message associated with cause is not automatically incorporated in this exception's
     * detail message.
     *
     * @param message the detail message (which is saved for later retrieval by the Throwable. getMessage() method).
     * @param cause   the cause (which is saved for later retrieval by the Throwable. getCause() method). (A null value
     *                is permitted, and indicates that the cause is nonexistent or unknown.)
     */
    public SingleUseException(String message, Throwable cause) {
        super(message, cause);
    }
}
