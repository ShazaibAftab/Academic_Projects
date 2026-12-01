/**
 * Thrown by the Captain class (and by NoticeBoard.addCaptain for a duplicate
 * handle) when an operation would create an invalid captain.
 * This is a CHECKED exception: callers must catch it or declare it.
 */
public class InvalidCaptainException extends Exception {
    public InvalidCaptainException(String message) {
        super(message);
    }
}
