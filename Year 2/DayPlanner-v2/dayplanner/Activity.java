package dayplanner;

import java.util.Objects;

/**
 * Provides the information and validation shared by every kind of activity.
 * A subclass supplies its type and makes a copy of itself when it is stored.
 */
public abstract class Activity {
    private String title;
    private Time startingTime;
    private Time endingTime;
    private String comment;

    /**
     * Creates an activity using the same validation as Assignment One.
     *
     * @param title a nonblank title
     * @param startingTime the starting date and time
     * @param endingTime the ending date and time, strictly after the start
     * @param comment an optional comment; null means empty
     * @throws IllegalArgumentException if the title or time period is invalid
     */
    protected Activity(String title, Time startingTime, Time endingTime, String comment) {
        setTitle(title);
        setTimePeriod(startingTime, endingTime);
        setComment(comment);
    }

    /**
     * Copies the shared attributes, including independent copies of both times.
     *
     * @param other an existing activity
     * @throws IllegalArgumentException if the activity is null
     */
    protected Activity(Activity other) {
        if (other == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }
        title = other.title;
        startingTime = new Time(other.startingTime);
        endingTime = new Time(other.endingTime);
        comment = other.comment;
    }

    /** Returns this activity's type, such as home, school, or other.
     *
     * @return this activity's type, such as home, school, or other
     */
    public abstract String getType();

    /** Returns a separate copy of this activity, retaining its actual subclass.
     *
     * @return a separate copy of this activity, retaining its actual subclass
     */
    public abstract Activity copy();

    /** Returns activity title.
     *
     * @return activity title
     */
    public String getTitle() {
        return title;
    }

    /** Returns a defensive copy of the starting time.
     *
     * @return a defensive copy of the starting time
     */
    public Time getStartingTime() {
        return new Time(startingTime);
    }

    /** Returns a defensive copy of the ending time.
     *
     * @return a defensive copy of the ending time
     */
    public Time getEndingTime() {
        return new Time(endingTime);
    }

    /** Returns optional comment, possibly empty.
     *
     * @return optional comment, possibly empty
     */
    public String getComment() {
        return comment;
    }

    /**
     * Changes the title after checking that it contains non-whitespace text.
     *
     * @param title replacement title
     * @throws IllegalArgumentException if the title is null or blank
     */
    public final void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }
        this.title = title.strip();
    }

    /** Copies or changes the specified value.
     *
     * @param comment replacement comment; null becomes empty
     */
    public final void setComment(String comment) {
        this.comment = (comment == null) ? "" : comment.strip();
    }

    /**
     * Changes the start without changing the end.
     *
     * @param startingTime a new start strictly before the existing end
     * @throws IllegalArgumentException if the new time is invalid
     */
    public void setStartingTime(Time startingTime) {
        setTimePeriod(startingTime, endingTime);
    }

    /**
     * Changes the end without changing the start.
     *
     * @param endingTime a new end strictly after the existing start
     * @throws IllegalArgumentException if the new time is invalid
     */
    public void setEndingTime(Time endingTime) {
        setTimePeriod(startingTime, endingTime);
    }

    /**
     * Validates and replaces both time endpoints together. Neither original
     * Time object is retained, so changes outside the activity cannot modify it.
     *
     * @param startingTime new start
     * @param endingTime new end
     * @throws IllegalArgumentException for null or out-of-order times
     */
    public final void setTimePeriod(Time startingTime, Time endingTime) {
        if (startingTime == null || endingTime == null) {
            throw new IllegalArgumentException("Starting and ending times are required.");
        }
        if (startingTime.compareTo(endingTime) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }
        this.startingTime = new Time(startingTime);
        this.endingTime = new Time(endingTime);
    }

    /**
     * Compares concrete types and all the common attributes. OtherActivity also
     * compares its location in an override.
     *
     * @param object object to compare
     * @return whether the objects have the same type and common values
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Activity other = (Activity) object;
        return title.equals(other.title)
                && startingTime.equals(other.startingTime)
                && endingTime.equals(other.endingTime)
                && comment.equals(other.comment);
    }

    /** Returns hash value consistent with equality, including the concrete type.
     *
     * @return hash value consistent with equality, including the concrete type
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), title, startingTime, endingTime, comment);
    }

    /** Returns the same labeled common fields used in Assignment One.
     *
     * @return the same labeled common fields used in Assignment One
     */
    @Override
    public String toString() {
        return "Type: " + getType()
                + "\nTitle: " + title
                + "\nStarting time: " + startingTime
                + "\nEnding time: " + endingTime
                + "\nComment: " + comment;
    }
}
