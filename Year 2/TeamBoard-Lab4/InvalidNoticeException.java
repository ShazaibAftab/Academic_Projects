/**
 * Thrown by the Notice classes (and by NoticeBoard.addTextNotice for an
 * unregistered handle) when an operation would create an invalid notice.
 * This is a CHECKED exception: callers must catch it or declare it.
 */
public class InvalidNoticeException extends Exception {
    public InvalidNoticeException(String message) {
        super(message);
    }
}
