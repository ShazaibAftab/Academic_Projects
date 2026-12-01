/** A notice containing a required text body. */
public class TextNotice extends Notice {
    private String body;

    public TextNotice(int id, String title, String body, Captain createdBy) throws InvalidNoticeException {
        super(id, title, createdBy);
        this.body = validatedBody(body);
    }

    public String getBody() {
        return body;
    }

    /** Validates the body and returns its trimmed representation. */
    private static String validatedBody(String body) throws InvalidNoticeException {
        if (body == null || body.trim().isEmpty()) {
            throw new InvalidNoticeException("A text notice's body cannot be blank.");
        }

        return body.trim();
    }

    /** Rejects blank bodies without altering the previous body. */
    public void setBody(String body) throws InvalidNoticeException {
        this.body = validatedBody(body);
    }

    /** Produces the required four-line notice printout. */
    @Override
    public String toString() {
        return "Notice #" + getId() + "\nPosted By: " + getCreatedBy().getFullName() + " (@" + getCreatedBy().getHandle() + ")" + "\nTitle: " + getTitle() + "\n" + body;
    }
}
