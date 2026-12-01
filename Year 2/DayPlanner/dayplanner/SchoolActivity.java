package dayplanner;

import java.util.Objects;

/** Stores the title, time period and comment for a school activity. */
public final class SchoolActivity {

    private String title;
    private Time startingTime;
    private Time endingTime;
    private String comment;

    /** Creates an untitled activity on January 1 of year 1, from 00:00 to 00:01. */
    public SchoolActivity() {
        this("Untitled", new Time(), new Time(1, 1, 1, 0, 1), "");
    }

    /**
     * Creates an activity with the supplied information.
     *
     * @param title nonblank title
     * @param startingTime time when the activity begins
     * @param endingTime time when the activity ends; must be after the start
     * @param comment optional comment; null is treated as empty
     * @throws IllegalArgumentException if a required value or the time order is invalid
     */
    public SchoolActivity(String title, Time startingTime, Time endingTime,
            String comment) {
        setTitle(title);
        setTimePeriod(startingTime, endingTime);
        setComment(comment);
    }

    /**
     * Copies an activity, including separate copies of its times.
     *
     * @param other activity to copy
     * @throws IllegalArgumentException if other is null
     */
    public SchoolActivity(SchoolActivity other) {
        if (other == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }

        title = other.title;
        startingTime = new Time(other.startingTime);
        endingTime = new Time(other.endingTime);
        comment = other.comment;
    }

    /** @return activity title */
    public String getTitle() {
        return title;
    }

    /** @return a copy of the starting time */
    public Time getStartingTime() {
        return new Time(startingTime);
    }

    /** @return a copy of the ending time */
    public Time getEndingTime() {
        return new Time(endingTime);
    }

    /** @return optional comment */
    public String getComment() {
        return comment;
    }

    /**
     * Changes the title after checking it is not blank.
     *
     * @param title replacement title
     * @throws IllegalArgumentException if title is null or blank
     */
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }

        this.title = title.strip();
    }

    /** @param comment replacement comment; null becomes an empty string */
    public void setComment(String comment) {
        if (comment == null) {
            this.comment = "";
        } else {
            this.comment = comment.strip();
        }
    }

    /**
     * Changes the starting time while keeping the existing ending time.
     *
     * @param startingTime new start, strictly before the end
     * @throws IllegalArgumentException if null or not before the end
     */
    public void setStartingTime(Time startingTime) {
        setTimePeriod(startingTime, endingTime);
    }

    /**
     * Changes the ending time while keeping the existing starting time.
     *
     * @param endingTime new end, strictly after the start
     * @throws IllegalArgumentException if null or not after the start
     */
    public void setEndingTime(Time endingTime) {
        setTimePeriod(startingTime, endingTime);
    }

    /**
     * Changes both endpoints after checking the complete period.
     *
     * @param startingTime new starting time
     * @param endingTime new ending time
     * @throws IllegalArgumentException for null times or a start at/after the end
     */
    public void setTimePeriod(Time startingTime, Time endingTime) {
        if (startingTime == null || endingTime == null) {
            throw new IllegalArgumentException("Starting and ending times are required.");
        }

        if (startingTime.compareTo(endingTime) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }

        // Copies prevent later changes to the supplied times from changing this activity.
        this.startingTime = new Time(startingTime);
        this.endingTime = new Time(endingTime);
    }

    /**
     * Checks the activity type and each stored value.
     *
     * @param object object being compared
     * @return true if the type and all values match
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SchoolActivity)) {
            return false;
        }

        SchoolActivity other = (SchoolActivity) object;

        return title.equals(other.title)
                && startingTime.equals(other.startingTime)
                && endingTime.equals(other.endingTime)
                && comment.equals(other.comment);
    }

    /** @return a hash value based on the activity's information */
    @Override
    public int hashCode() {
        return Objects.hash(title, startingTime, endingTime, comment);
    }

    /** @return the activity's labeled details */
    @Override
    public String toString() {
        return "Type: school"
                + "\nTitle: " + title
                + "\nStarting time: " + startingTime
                + "\nEnding time: " + endingTime
                + "\nComment: " + comment;
    }
}
