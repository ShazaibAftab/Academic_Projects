package dayplanner;

import java.util.Objects;

/** A non-home, non-school activity with its own required location. */
public final class OtherActivity extends Activity {
    private String location;

    /** Creates the same default other activity used in Assignment One. */
    public OtherActivity() {
        this("Untitled", new Time(), new Time(1, 1, 1, 0, 1), "", "Unspecified");
    }

    /**
     * Creates an other activity with a location in addition to common fields.
     *
     * @param title nonblank title
     * @param startingTime start of the activity
     * @param endingTime end, strictly after the start
     * @param comment optional comment
     * @param location nonblank location
     */
    public OtherActivity(String title, Time startingTime, Time endingTime,
            String comment, String location) {
        super(title, startingTime, endingTime, comment);
        setLocation(location);
    }

    /** Copies or changes the specified value.
     *
     * @param other other activity to copy, including its location
     */
    public OtherActivity(OtherActivity other) {
        super(other);
        location = other.location;
    }

    /** Returns the location.
     *
     * @return the location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Replaces the location only if it is not blank.
     *
     * @param location replacement location
     * @throws IllegalArgumentException for a blank or null location
     */
    public void setLocation(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be blank.");
        }
        this.location = location.strip();
    }

    /** Returns the file and display type for an other activity.
     *
     * @return the file and display type for an other activity
     */
    @Override
    public String getType() {
        return "other";
    }

    /** Returns a separate other activity with the same values.
     *
     * @return a separate other activity with the same values
     */
    @Override
    public OtherActivity copy() {
        return new OtherActivity(this);
    }

    /** Returns whether both activities have the same shared values and location.
     *
     * @return whether both activities have the same shared values and location
     */
    @Override
    public boolean equals(Object object) {
        return super.equals(object)
                && location.equals(((OtherActivity) object).location);
    }

    /** Returns hash value including the location.
     *
     * @return hash value including the location
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), location);
    }

    /** Returns standard activity details followed by the other-activity location.
     *
     * @return standard activity details followed by the other-activity location
     */
    @Override
    public String toString() {
        return super.toString() + "\nLocation: " + location;
    }
}
