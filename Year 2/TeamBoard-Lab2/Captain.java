public class Captain {
    private final String fullName;
    private final String handle;

    public Captain(String fullName, String handle) {
        this.fullName = fullName.trim();
        this.handle = handle.trim().toLowerCase(java.util.Locale.ROOT);
    }

    public String getFullName() {
        return fullName;
    }

    public String getHandle() {
        return handle;
    }
}
