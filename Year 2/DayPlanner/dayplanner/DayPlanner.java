package dayplanner;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Stores activities in three fixed arrays and handles the add, search and quit commands.
 */
public final class DayPlanner {

    /** Number of activities allowed in each array by default. */
    public static final int DEFAULT_CAPACITY = 100;

    private final HomeActivity[] homeActivities;
    private final SchoolActivity[] schoolActivities;
    private final OtherActivity[] otherActivities;

    private int homeCount;
    private int schoolCount;
    private int otherCount;

    /** Creates an empty planner with 100 spaces for each activity type. */
    public DayPlanner() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Creates an empty planner with the same fixed capacity for each type.
     *
     * @param capacity positive number of spaces in each array
     * @throws IllegalArgumentException if capacity is not positive
     */
    public DayPlanner(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        homeActivities = new HomeActivity[capacity];
        schoolActivities = new SchoolActivity[capacity];
        otherActivities = new OtherActivity[capacity];

        homeCount = 0;
        schoolCount = 0;
        otherCount = 0;
    }

    /**
     * Adds a copy of a home activity if space is available.
     *
     * @param activity activity to add
     * @return true if added, or false if the home array is full
     * @throws IllegalArgumentException if activity is null
     */
    public boolean addActivity(HomeActivity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }

        if (homeCount >= homeActivities.length) {
            return false;
        }

        homeActivities[homeCount] = new HomeActivity(activity);
        homeCount++;
        return true;
    }

    /**
     * Adds a copy of a school activity if space is available.
     *
     * @param activity activity to add
     * @return true if added, or false if the school array is full
     * @throws IllegalArgumentException if activity is null
     */
    public boolean addActivity(SchoolActivity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }

        if (schoolCount >= schoolActivities.length) {
            return false;
        }

        schoolActivities[schoolCount] = new SchoolActivity(activity);
        schoolCount++;
        return true;
    }

    /**
     * Adds a copy of an other activity if space is available.
     *
     * @param activity activity to add
     * @return true if added, or false if the other array is full
     * @throws IllegalArgumentException if activity is null
     */
    public boolean addActivity(OtherActivity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }

        if (otherCount >= otherActivities.length) {
            return false;
        }

        otherActivities[otherCount] = new OtherActivity(activity);
        otherCount++;
        return true;
    }

    private static String normalizeType(String type, boolean allowBlank) {
        if (type == null) {
            type = "";
        }

        type = type.strip().toLowerCase(Locale.ROOT);

        if (type.isEmpty() && allowBlank) {
            return "";
        }

        if (type.equals("home") || type.equals("h")) {
            return "home";
        }

        if (type.equals("school") || type.equals("s")) {
            return "school";
        }

        if (type.equals("other") || type.equals("o")) {
            return "other";
        }

        throw new IllegalArgumentException("Enter home (h), school (s), or other (o)."
                + " Leave blank only when searching all types.");
    }

    private boolean isFull(String type) {
        if (type.equals("home")) {
            return homeCount >= homeActivities.length;
        }

        if (type.equals("school")) {
            return schoolCount >= schoolActivities.length;
        }

        return otherCount >= otherActivities.length;
    }

    private static void checkTimePeriod(Time start, Time end) {
        // A null endpoint means that side of a search period is open.
        if (start != null && end != null && start.compareTo(end) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }
    }

    private static String[] getWords(String text) {
        // Letters and digits form words. Spaces and punctuation separate them.
        return text.toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+");
    }

    private static String checkKeywords(String keywords) {
        if (keywords == null || keywords.isBlank()) {
            return "";
        }

        String[] words = getWords(keywords);

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                return keywords.strip();
            }
        }

        throw new IllegalArgumentException("Keywords must contain at least one letter or number.");
    }

    private static boolean matchesKeywords(String title, String keywords) {
        if (keywords.isEmpty()) {
            return true;
        }

        String[] titleWords = getWords(title);
        String[] searchWords = getWords(keywords);

        for (int i = 0; i < searchWords.length; i++) {
            if (searchWords[i].isEmpty()) {
                continue;
            }

            boolean found = false;

            for (int j = 0; j < titleWords.length; j++) {
                if (searchWords[i].equals(titleWords[j])) {
                    found = true;
                    break;
                }
            }

            // Every requested word must appear somewhere in the title.
            if (!found) {
                return false;
            }
        }

        return true;
    }

    private static boolean matchesPeriod(Time activityStart, Time activityEnd,
            Time searchStart, Time searchEnd) {
        if (searchStart != null && activityStart.compareTo(searchStart) < 0) {
            return false;
        }

        if (searchEnd != null && activityEnd.compareTo(searchEnd) > 0) {
            return false;
        }

        return true;
    }

    /**
     * Searches the selected activity arrays. Every supplied condition must match.
     * The activity's complete period must fit inside the search period, including its boundaries.
     *
     * @param type home, school, other or its first letter; blank/null searches all types
     * @param keywords required title words; blank/null means any title
     * @param start earliest allowed start, or null for no lower limit
     * @param end latest allowed end, or null for no upper limit
     * @return matching activity details, or a no-match message
     * @throws IllegalArgumentException for invalid type, keywords or time order
     */
    public String searchActivities(String type, String keywords, Time start, Time end) {
        type = normalizeType(type, true);
        keywords = checkKeywords(keywords);
        checkTimePeriod(start, end);

        StringBuilder results = new StringBuilder();

        if (type.isEmpty() || type.equals("home")) {
            for (int i = 0; i < homeCount; i++) {
                HomeActivity activity = homeActivities[i];

                if (matchesKeywords(activity.getTitle(), keywords)
                        && matchesPeriod(activity.getStartingTime(), activity.getEndingTime(), start, end)) {
                    results.append(activity.toString());
                    results.append("\n\n");
                }
            }
        }

        if (type.isEmpty() || type.equals("school")) {
            for (int i = 0; i < schoolCount; i++) {
                SchoolActivity activity = schoolActivities[i];

                if (matchesKeywords(activity.getTitle(), keywords)
                        && matchesPeriod(activity.getStartingTime(), activity.getEndingTime(), start, end)) {
                    results.append(activity.toString());
                    results.append("\n\n");
                }
            }
        }

        if (type.isEmpty() || type.equals("other")) {
            for (int i = 0; i < otherCount; i++) {
                OtherActivity activity = otherActivities[i];

                if (matchesKeywords(activity.getTitle(), keywords)
                        && matchesPeriod(activity.getStartingTime(), activity.getEndingTime(), start, end)) {
                    results.append(activity.toString());
                    results.append("\n\n");
                }
            }
        }

        if (results.length() == 0) {
            return "No matching activities.\n";
        }

        return results.toString();
    }

    private static String readLine(Scanner input, PrintStream output, String prompt) {
        output.print(prompt);
        output.flush();

        // nextLine throws NoSuchElementException at EOF; run handles it in one place.
        return input.nextLine();
    }

    private static String readType(Scanner input, PrintStream output, boolean allowBlank) {
        String prompt = "Activity type: home (h), school (s), other (o): ";

        if (allowBlank) {
            prompt = "Activity type: home (h), school (s), other (o) [blank = all]: ";
        }

        while (true) {
            String type = readLine(input, output, prompt);

            try {
                return normalizeType(type, allowBlank);
            } catch (IllegalArgumentException exception) {
                output.println(exception.getMessage());
            }
        }
    }

    private static String readRequiredText(Scanner input, PrintStream output, String field) {
        while (true) {
            String text = readLine(input, output, field + ": ");

            if (!text.isBlank()) {
                return text.strip();
            }

            output.println(field + " cannot be blank. Try again.");
        }
    }

    private static Time readTime(Scanner input, PrintStream output, String field, boolean allowBlank) {
        String prompt = field + " (year/month/day, hour:minute): ";

        if (allowBlank) {
            prompt = field + " (year/month/day, hour:minute) [blank = open]: ";
        }

        while (true) {
            String text = readLine(input, output, prompt);

            if (allowBlank && text.isBlank()) {
                return null;
            }

            try {
                return Time.parse(text);
            } catch (IllegalArgumentException exception) {
                output.println(exception.getMessage());
            }
        }
    }

    private static Time readEndingTime(Scanner input, PrintStream output,
            Time start, boolean allowBlank) {
        while (true) {
            Time end = readTime(input, output, "Ending time", allowBlank);

            try {
                checkTimePeriod(start, end);
                return end;
            } catch (IllegalArgumentException exception) {
                output.println(exception.getMessage());
            }
        }
    }

    private void addFromInput(Scanner input, PrintStream output) {
        String type = readType(input, output, false);

        // Check the selected array before collecting the activity's details.
        if (isFull(type)) {
            output.println("The " + type + " activity array is full. Activity was not added.");
            return;
        }

        String title = readRequiredText(input, output, "Title");
        Time start = readTime(input, output, "Starting time", false);
        Time end = readEndingTime(input, output, start, false);
        String comment = readLine(input, output, "Comment [optional]: ");

        // Nothing is stored until every required field has been entered.
        if (type.equals("home")) {
            HomeActivity activity = new HomeActivity(title, start, end, comment);
            addActivity(activity);
        } else if (type.equals("school")) {
            SchoolActivity activity = new SchoolActivity(title, start, end, comment);
            addActivity(activity);
        } else {
            String location = readRequiredText(input, output, "Location");
            OtherActivity activity = new OtherActivity(title, start, end, comment, location);
            addActivity(activity);
        }

        output.println("Activity added.");
    }

    private void searchFromInput(Scanner input, PrintStream output) {
        String type = readType(input, output, true);
        String keywords;

        while (true) {
            String text = readLine(input, output, "Title keywords [blank = any]: ");

            try {
                keywords = checkKeywords(text);
                break;
            } catch (IllegalArgumentException exception) {
                output.println(exception.getMessage());
            }
        }

        Time start = readTime(input, output, "Starting time", true);
        Time end = readEndingTime(input, output, start, true);
        String results = searchActivities(type, keywords, start, end);

        output.print(results);
    }

    /**
     * Runs the planner using the supplied input and output streams.
     * Passing streams allows tests to supply input without someone typing it.
     * This method leaves the caller's streams open.
     *
     * @param source input to read
     * @param output destination for prompts and results
     */
    public void run(InputStream source, PrintStream output) {
        Scanner input = new Scanner(source, StandardCharsets.UTF_8);
        boolean finished = false;

        output.println("DayPlanner - add (a), search (s), quit (q).");

        try {
            while (!finished) {
                String command = readLine(input, output, "Command: ");
                command = command.strip().toLowerCase(Locale.ROOT);

                if (command.equals("add") || command.equals("a")) {
                    addFromInput(input, output);
                } else if (command.equals("search") || command.equals("s")) {
                    searchFromInput(input, output);
                } else if (command.equals("quit") || command.equals("q")) {
                    finished = true;
                } else {
                    output.println("Invalid command. Enter add (a), search (s), or quit (q).");
                }
            }

            output.println("Goodbye.");
        } catch (NoSuchElementException exception) {
            output.println("\nEnd of input. Goodbye.");
        }
    }

    /**
     * Starts the interactive program.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        DayPlanner planner = new DayPlanner();
        planner.run(System.in, System.out);
    }
}
