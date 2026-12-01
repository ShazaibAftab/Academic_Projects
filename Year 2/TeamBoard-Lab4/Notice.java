/** Common data shared by all notice types. */
public abstract class Notice {
    private final int id;
    private String title;
    private final Captain createdBy;

    /** Validates the title and author before storing this notice. */
    public Notice(int id, String title, Captain createdBy) throws InvalidNoticeException {
        if (createdBy == null) {
            throw new InvalidNoticeException("A notice must have a registered captain.");
        }

        this.title = validatedTitle(title);
        this.id = id;
        this.createdBy = createdBy;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    /** Returns the same Captain object referenced when this notice was created. */
    public Captain getCreatedBy() {
        return createdBy;
    }

    /** Validates the title, returning its trimmed representation. */
    private static String validatedTitle(String title) throws InvalidNoticeException {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidNoticeException("A notice's title cannot be blank.");
        }
        
        return title.trim();
    }

    /** Rejects blank titles without changing the existing title. */
    public void setTitle(String title) throws InvalidNoticeException {
        this.title = validatedTitle(title);
    }
}
