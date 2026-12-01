package dayplanner;

import java.util.Locale;
import java.util.Objects;

/**
 * Stores a valid date and time using the Gregorian calendar.
 * Times have minute precision and do not include a time zone.
 */
public final class Time implements Comparable<Time> {

    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;

    /** Creates January 1 of year 1 at midnight. */
    public Time() {
        this(1, 1, 1, 0, 0);
    }

    /**
     * Creates a time after checking all five values.
     *
     * @param year positive year
     * @param month month from 1 to 12
     * @param day valid day for the month and year
     * @param hour hour from 0 to 23
     * @param minute minute from 0 to 59
     * @throws IllegalArgumentException if any value is invalid
     */
    public Time(int year, int month, int day, int hour, int minute) {
        setTime(year, month, day, hour, minute);
    }

    /**
     * Copies another time.
     *
     * @param other time to copy
     * @throws IllegalArgumentException if the time is null
     */
    public Time(Time other) {
        if (other == null) {
            throw new IllegalArgumentException("Time cannot be null.");
        }

        setTime(other.year, other.month, other.day, other.hour, other.minute);
    }

    /**
     * Converts text such as "2026/9/10, 17:30" into a Time object.
     *
     * @param text date and time entered by the user
     * @return a validated time
     * @throws IllegalArgumentException for invalid format or values
     */
    public static Time parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Time is required.");
        }

        // Keep empty parts so an incomplete date or time is rejected.
        String[] parts = text.strip().split(",", -1);

        if (parts.length != 2) {
            throw new IllegalArgumentException(
                    "Use year/month/day, hour:minute (for example 2026/9/10, 17:30).");
        }

        String[] dateParts = parts[0].strip().split("/", -1);
        String[] timeParts = parts[1].strip().split(":", -1);

        if (dateParts.length != 3 || timeParts.length != 2) {
            throw new IllegalArgumentException("Use year/month/day, hour:minute.");
        }

        int year = readNumber(dateParts[0]);
        int month = readNumber(dateParts[1]);
        int day = readNumber(dateParts[2]);
        int hour = readNumber(timeParts[0]);
        int minute = readNumber(timeParts[1]);

        return new Time(year, month, day, hour, minute);
    }

    private static int readNumber(String text) {
        String number = text.strip();

        if (!number.matches("[0-9]+")) {
            throw new IllegalArgumentException("Each time value must contain decimal digits only.");
        }

        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Time components must fit in a Java integer.");
        }
    }

    /**
     * Checks the Gregorian leap-year rule.
     *
     * @param year year to check
     * @return true if the year is positive and is a leap year
     */
    public static boolean isLeapYear(int year) {
        if (year < 1) {
            return false;
        }

        if (year % 400 == 0) {
            return true;
        }

        if (year % 100 == 0) {
            return false;
        }

        return year % 4 == 0;
    }

    private static int daysInMonth(int year, int month) {
        if (month == 2) {
            if (isLeapYear(year)) {
                return 29;
            }

            return 28;
        }

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }

        return 31;
    }

    /**
     * Replaces the time only after every new value has passed validation.
     * A failed update leaves the original time unchanged.
     *
     * @param year positive year
     * @param month month from 1 to 12
     * @param day valid day for the month and year
     * @param hour hour from 0 to 23
     * @param minute minute from 0 to 59
     * @throws IllegalArgumentException if any value is invalid
     */
    public void setTime(int year, int month, int day, int hour, int minute) {
        if (year < 1) {
            throw new IllegalArgumentException("Year must be positive.");
        }

        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be 1 to 12.");
        }

        int maximumDay = daysInMonth(year, month);

        if (day < 1 || day > maximumDay) {
            throw new IllegalArgumentException("Day must be 1 to " + maximumDay + " for this month.");
        }

        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be 0 to 23.");
        }

        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Minute must be 0 to 59.");
        }

        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.minute = minute;
    }

    /** Returns year.
     *
     * @return year
     */
    public int getYear() {
        return year;
    }

    /** Returns month.
     *
     * @return month
     */
    public int getMonth() {
        return month;
    }

    /** Returns day of the month.
     *
     * @return day of the month
     */
    public int getDay() {
        return day;
    }

    /** Returns hour.
     *
     * @return hour
     */
    public int getHour() {
        return hour;
    }

    /** Returns minute.
     *
     * @return minute
     */
    public int getMinute() {
        return minute;
    }

    /** Copies or changes the specified value.
     *
     * @param year new year; the resulting date must still be valid
     */
    public void setYear(int year) {
        setTime(year, month, day, hour, minute);
    }

    /** Copies or changes the specified value.
     *
     * @param month new month; the resulting date must still be valid
     */
    public void setMonth(int month) {
        setTime(year, month, day, hour, minute);
    }

    /** Copies or changes the specified value.
     *
     * @param day valid replacement day
     */
    public void setDay(int day) {
        setTime(year, month, day, hour, minute);
    }

    /** Copies or changes the specified value.
     *
     * @param hour replacement hour from 0 to 23
     */
    public void setHour(int hour) {
        setTime(year, month, day, hour, minute);
    }

    /** Copies or changes the specified value.
     *
     * @param minute replacement minute from 0 to 59
     */
    public void setMinute(int minute) {
        setTime(year, month, day, hour, minute);
    }

    /**
     * Compares the components from the largest unit to the smallest.
     *
     * @param other time to compare with this time
     * @return a negative value if earlier, zero if equal, or a positive value if later
     * @throws NullPointerException if other is null
     */
    @Override
    public int compareTo(Time other) {
        if (other == null) {
            throw new NullPointerException("Comparison time cannot be null.");
        }

        if (year != other.year) {
            return Integer.compare(year, other.year);
        }

        if (month != other.month) {
            return Integer.compare(month, other.month);
        }

        if (day != other.day) {
            return Integer.compare(day, other.day);
        }

        if (hour != other.hour) {
            return Integer.compare(hour, other.hour);
        }

        return Integer.compare(minute, other.minute);
    }

    /**
     * Checks whether another object stores the same time.
     *
     * @param object object being compared
     * @return true if all five components match
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Time)) {
            return false;
        }

        Time other = (Time) object;
        return compareTo(other) == 0;
    }

    /** Returns a hash value based on the five components.
     *
     * @return a hash value based on the five components
     */
    @Override
    public int hashCode() {
        return Objects.hash(year, month, day, hour, minute);
    }

    /** Returns the time in year/month/day, hour:minute format.
     *
     * @return the time in year/month/day, hour:minute format
     */
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%04d/%02d/%02d, %02d:%02d",
                year, month, day, hour, minute);
    }
}
