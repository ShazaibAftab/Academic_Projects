package dayplanner;

/** A school activity, inheriting the common activity details and validation. */
public final class SchoolActivity extends Activity {
    /** Creates the same default school activity used in Assignment One. */
    public SchoolActivity() {
        this("Untitled", new Time(), new Time(1, 1, 1, 0, 1), "");
    }

    /**
     * Creates a school activity.
     *
     * @param title nonblank title
     * @param startingTime start of the activity
     * @param endingTime end, strictly after the start
     * @param comment optional comment
     */
    public SchoolActivity(String title, Time startingTime, Time endingTime, String comment) {
        super(title, startingTime, endingTime, comment);
    }

    /** Copies or changes the specified value.
     *
     * @param other school activity to copy
     */
    public SchoolActivity(SchoolActivity other) {
        super(other);
    }

    /** Returns the file and display type for a school activity.
     *
     * @return the file and display type for a school activity
     */
    @Override
    public String getType() {
        return "school";
    }

    /** Returns a separate school activity with the same values.
     *
     * @return a separate school activity with the same values
     */
    @Override
    public SchoolActivity copy() {
        return new SchoolActivity(this);
    }
}
