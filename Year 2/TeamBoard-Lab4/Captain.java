import java.util.Locale;

/** A registered captain, identified by a unique, lowercase handle on a board. */
public class Captain {
    private String fullName;
    private String handle;

    /** Creates a captain using validated, trimmed values. */
    public Captain(String fullName, String handle) throws InvalidCaptainException {
        this.fullName = validatedName(fullName);
        this.handle = validatedHandle(handle, this.fullName);
    }

    public String getFullName() {
        return fullName;
    }

    public String getHandle() {
        return handle;
    }

    /** Validates and trims a full name before any object state is changed. */
    private static String validatedName(String fullName) throws InvalidCaptainException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidCaptainException("A captain's full name cannot be blank.");
        }

        return fullName.trim();
    }

    /** Validates a single-word handle and applies its default and lowercase rules. */
    private static String validatedHandle(String handle, String fullName) throws InvalidCaptainException {
        String candidate = handle == null ? "" : handle.trim();

        if (candidate.isEmpty()) {
            if (fullName == null || fullName.trim().isEmpty()) {
                throw new InvalidCaptainException("A captain needs a name before a default handle.");
            }

            candidate = fullName.trim().split("\\s+", 2)[0];
        }

        for (int i = 0; i < candidate.length(); i++) {
            char ch = candidate.charAt(i);

            if (Character.isWhitespace(ch) || Character.isSpaceChar(ch)) {
                throw new InvalidCaptainException("A captain's handle cannot contain spaces.");
            }
        }
        
        return candidate.toLowerCase(Locale.ROOT);
    }

    /** Replaces the name only if it is not null or blank. */
    public void setFullName(String fullName) throws InvalidCaptainException {
        this.fullName = validatedName(fullName);
    }

    /** A blank handle defaults to the first word of the captain's full name. */
    public void setHandle(String handle) throws InvalidCaptainException {
        this.handle = validatedHandle(handle, fullName);
    }
}
