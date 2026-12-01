package dayplanner;

/** A home activity, inheriting the common activity details and validation. */
public final class HomeActivity extends Activity {
    /** Creates the same default home activity used in Assignment One. */
    public HomeActivity() {
        this("Untitled", new Time(), new Time(1, 1, 1, 0, 1), "");
    }

    /**
     * Creates a home activity.
     *
     * @param title nonblank title
     * @param startingTime start of the activity
     * @param endingTime end, strictly after the start
     * @param comment optional comment
     */
    public HomeActivity(String title, Time startingTime, Time endingTime, String comment) {
        super(title, startingTime, endingTime, comment);
    }

    /** Copies or changes the specified value.
     *
     * @param other home activity to copy
     */
    public HomeActivity(HomeActivity other) {
        super(other);
    }

    /** Returns the file and display type for a home activity.
     *
     * @return the file and display type for a home activity
     */
    @Override
    public String getType() {
        return "home";
    }

    /** Returns a separate home activity with the same values.
     *
     * @return a separate home activity with the same values
     */
    @Override
    public HomeActivity copy() {
        return new HomeActivity(this);
    }
}
