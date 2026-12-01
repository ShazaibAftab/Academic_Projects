package dayplanner;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

/**
 * Stores all types of activity in one ArrayList and supports indexed searches.
 * The command interface and search filters are retained from Assignment One.
 * Saved activities are loaded at startup and written on program termination.
 */
public final class DayPlanner {

    /** Initial size of the dynamically growing ArrayList, for compatibility. */
    public static final int DEFAULT_CAPACITY = 100;

    private final ArrayList<Activity> activities;
    private final HashMap<String, ArrayList<Integer>> titleIndex;

    /** Creates a new planner with an initially empty activity list. */
    public DayPlanner() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Creates an empty planner with an initial ArrayList capacity (not a limit).
     * The former fixed-capacity constructor is retained for compatibility with
     * Assignment One, but the list now grows automatically as needed.
     *
     * @param capacity positive initial capacity
     * @throws IllegalArgumentException if capacity is not positive
     */
    public DayPlanner(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        activities = new ArrayList<>(capacity);
        titleIndex = new HashMap<>();
    }

    /** Returns the number of activities currently stored.
     *
     * @return the number of activities currently stored
     */
    public int getActivityCount() {
        return activities.size();
    }

    /**
     * Adds a defensive copy of an activity and immediately indexes its title.
     * The index stores each list position at most once for each unique word,
     * even when the title repeats that word.
     *
     * @param activity a home, school or other activity
     * @return true (the ArrayList grows and has no fixed capacity limit)
     * @throws IllegalArgumentException if activity is null
     */
    public boolean addActivity(Activity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }
        Activity stored = activity.copy();
        int position = activities.size();
        activities.add(stored);

        Set<String> uniqueWords = new HashSet<>();
        for (String word : getWords(stored.getTitle())) {
            if (!word.isEmpty() && uniqueWords.add(word)) {
                titleIndex.computeIfAbsent(word, key -> new ArrayList<>()).add(position);
            }
        }
        return true;
    }

    /**
     * Converts supported short and long type names to a single canonical name.
     *
     * @param type user-supplied activity type
     * @param allowBlank whether blank means all types
     * @return home, school, other, or an empty string for all
     */
    private static String normalizeType(String type, boolean allowBlank) {
        String normalized = type == null ? "" : type.strip().toLowerCase(Locale.ROOT);

        if (normalized.isEmpty() && allowBlank) {
            return "";
        }

        switch (normalized) {
            case "h":
            case "home":
                return "home";
            case "s":
            case "school":
                return "school";
            case "o":
            case "other":
                return "other";
            default:
                throw new IllegalArgumentException("Enter home (h), school (s), or other (o)." + " Leave blank only when searching all types.");
        }
    }

    /**
     * Checks the optional search interval. A missing endpoint means no bound.
     *
     * @param start earliest acceptable beginning
     * @param end latest acceptable ending
     */
    private static void checkTimePeriod(Time start, Time end) {
        if (start != null && end != null && start.compareTo(end) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }
    }

    /**
     * Splits text into case-independent complete alphanumeric words.
     * This is shared by both index creation and queries to prevent differences
     * between what is indexed and what can be searched.
     *
     * @param text title or requested keywords
     * @return normalized tokens, possibly including empty separators
     */
    private static String[] getWords(String text) {
        return text.toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+");
    }

    /**
     * Validates search keywords without changing their original meaning.
     * Blank text is an unrestricted title search; punctuation alone is not.
     *
     * @param keywords user-entered keywords
     * @return trimmed keywords, or an empty string for no filter
     */
    private static String checkKeywords(String keywords) {
        if (keywords == null || keywords.isBlank()) {
            return "";
        }

        for (String word : getWords(keywords)) {
            if (!word.isEmpty()) {
                return keywords.strip();
            }
        }

        throw new IllegalArgumentException("Keywords must contain at least one letter or number.");
    }

    /**
     * Returns the sorted intersection of two sorted lists of ArrayList positions.
     * Using two indices avoids scanning every activity when keywords are supplied.
     *
     * @param first possible list positions
     * @param second positions for the next keyword
     * @return positions present in both inputs, in ascending order
     */
    private static ArrayList<Integer> intersect(ArrayList<Integer> first, ArrayList<Integer> second) {
        ArrayList<Integer> both = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < first.size() && j < second.size()) {
            int a = first.get(i);
            int b = second.get(j);

            if (a == b) {
                both.add(a);
                i++;
                j++;
            }
            else if (a < b) {
                i++;
            }
            else {
                j++;
            }
        }

        return both;
    }

    /**
     * Determines which activity positions match every requested title word.
     * For no keywords, all positions are returned for sequential filtering.
     * Otherwise, only the HashMap posting lists are intersected.
     *
     * @param keywords validated (possibly blank) query
     * @return ascending list of candidate positions
     */
    private ArrayList<Integer> matchingPositions(String keywords) {
        if (keywords.isEmpty()) {
            ArrayList<Integer> all = new ArrayList<>();
            
            for (int i = 0; i < activities.size(); i++) {
                all.add(i);
            }

            return all;
        }

        ArrayList<Integer> candidates = null;
        Set<String> seen = new HashSet<>();

        for (String word : getWords(keywords)) {
            if (word.isEmpty() || !seen.add(word)) {
                continue;
            }

            ArrayList<Integer> matches = titleIndex.get(word);

            if (matches == null) {
                return new ArrayList<>();
            }
            if (candidates == null) {
                candidates = new ArrayList<>(matches);
            }
            else {
                candidates = intersect(candidates, matches);
            }
            if (candidates.isEmpty()) {
                break;
            }
        }

        return candidates == null ? new ArrayList<>() : candidates;
    }

    /**
     * Checks that a whole activity falls within the requested time window.
     * This preserves Assignment One's full-containment interpretation, with
     * inclusive outer boundaries and unrestricted null endpoints.
     *
     * @param activity activity to check
     * @param start earliest allowed activity start, or null
     * @param end latest allowed activity end, or null
     * @return true if both applicable time constraints hold
     */
    private static boolean matchesPeriod(Activity activity, Time start, Time end) {
        return (start == null || activity.getStartingTime().compareTo(start) >= 0) && (end == null || activity.getEndingTime().compareTo(end) <= 0);
    }

    /**
     * Searches by any combination of type, all complete title words and time.
     * A keyword query first intersects the HashMap's indexed positions; only
     * those positions are checked for the remaining filters. As in Assignment
     * One, output groups home, then school, then other, in insertion order.
     *
     * @param type home, school, other or a short alias; blank searches all types
     * @param keywords all words required in the title, case-insensitively
     * @param start lower bound on activity start, or null
     * @param end upper bound on activity end, or null
     * @return matching activity descriptions, or a no-match message
     * @throws IllegalArgumentException for an invalid filter or time interval
     */
    public String searchActivities(String type, String keywords, Time start, Time end) {
        String wantedType = normalizeType(type, true);
        String wantedWords = checkKeywords(keywords);
        checkTimePeriod(start, end);

        StringBuilder home = new StringBuilder();
        StringBuilder school = new StringBuilder();
        StringBuilder other = new StringBuilder();

        for (int position : matchingPositions(wantedWords)) {
            Activity activity = activities.get(position);
            if ((!wantedType.isEmpty() && !activity.getType().equals(wantedType)) || !matchesPeriod(activity, start, end)) {
                continue;
            }

            StringBuilder destination;

            if (activity instanceof HomeActivity) {
                destination = home;
            }
            else if (activity instanceof SchoolActivity) {
                destination = school;
            }
            else {
                destination = other;
            }

            destination.append(activity).append("\n\n");
        }

        if (home.length() + school.length() + other.length() == 0) {
            return "No matching activities.\n";
        }

        return home.toString() + school + other;
    }

    /**
     * Escapes special characters so any single-line title or comment survives
     * a save/load cycle without confusing the surrounding double quotes.
     *
     * @param value data to save
     * @return a quoted, escaped value
     */
    private static String quoteValue(String value) {
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "\"";
    }

    /**
     * Reads the optional quoted value format used by saveActivities.
     * Non-quoted values are also accepted for compatibility with simple files.
     *
     * @param value text to decode
     * @return decoded field value
     * @throws IllegalArgumentException for an incomplete quoted value
     */
    private static String unquoteValue(String value) {
        String text = value.strip();
        boolean straight = text.length() >= 2 && text.startsWith("\"") && text.endsWith("\"");
        boolean curly = text.length() >= 2 && text.startsWith("\u201c") && text.endsWith("\u201d");

        if (!straight && !curly) {
            if (text.startsWith("\"") || text.startsWith("\u201c")) {
                throw new IllegalArgumentException("Missing closing quotation mark.");
            }

            return text;
        }

        String interior = text.substring(1, text.length() - 1);

        if (curly) {
            return interior;
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < interior.length(); i++) {
            char ch = interior.charAt(i);

            if (ch != '\\') {
                result.append(ch);
                continue;
            }
            if (++i >= interior.length()) {
                throw new IllegalArgumentException("Incomplete escape in quoted value.");
            }

            switch (interior.charAt(i)) {
                case 'n':
                    result.append('\n');
                    break;
                case 'r':
                    result.append('\r');
                    break;
                case 't':
                    result.append('\t');
                    break;
                case '\\':
                    result.append('\\');
                    break;
                case '"':
                    result.append('"');
                    break;
                default:
                    throw new IllegalArgumentException("Unrecognized escape in quoted value.");
            }
        }
        
        return result.toString();
    }

    /**
     * Constructs the correct Activity subclass from a saved record.
     * Required fields and dates are validated by the same constructors used
     * during interactive adds. Missing comments are treated as empty.
     *
     * @param fields fields found between two type lines
     * @return a validated activity
     */
    private static Activity makeActivity(Map<String, String> fields) {
        String type = normalizeType(fields.get("type"), false);
        String title = fields.get("title");
        Time start = Time.parse(fields.get("start"));
        Time end = Time.parse(fields.get("end"));
        String comment = fields.getOrDefault("comment", "");
        switch (type) {
            case "home":
                return new HomeActivity(title, start, end, comment);
            case "school":
                return new SchoolActivity(title, start, end, comment);
            default:
                return new OtherActivity(title, start, end, comment, fields.get("location"));
        }
    }

    /**
     * Adds a complete record from the input file or warns if it is invalid.
     * This prevents one malformed activity from stopping later valid records.
     *
     * @param fields saved values for one activity
     * @param errors stream receiving file input warnings
     * @param lineNumber line where the next record begins or EOF is reached
     * @return 1 if an activity was loaded; otherwise 0
     */
    private int finishRecord(Map<String, String> fields, PrintStream errors, int lineNumber) {
        if (fields.isEmpty()) {
            return 0;
        }
        try {
            addActivity(makeActivity(fields));
            return 1;
        } catch (IllegalArgumentException exception) {
            errors.println("Warning: skipping invalid activity near line " + lineNumber
                    + ": " + exception.getMessage());
            return 0;
        }
    }

    /**
     * Loads saved activities, if the file exists, directly into the ArrayList.
     * Each add updates the HashMap before the user can begin searching. A line
     * starting with type begins a new record; blank lines are ignored.
     * A missing file is normal for the first program run.
     *
     * @param filename path to the activity text file
     * @param errors stream for warnings about malformed records or I/O failures
     * @return number of valid activities loaded
     * @throws IllegalArgumentException if filename or errors is null
     */
    public int loadActivities(Path filename, PrintStream errors) {
        if (filename == null || errors == null) {
            throw new IllegalArgumentException("Filename and error stream are required.");
        }
        int loaded = 0;
        int lineNumber = 0;
        Map<String, String> fields = new HashMap<>();
        try (BufferedReader reader = Files.newBufferedReader(filename, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                int equalsSign = line.indexOf('=');
                if (equalsSign <= 0) {
                    errors.println("Warning: ignoring invalid file line " + lineNumber + ".");
                    continue;
                }
                String key = line.substring(0, equalsSign).strip().toLowerCase(Locale.ROOT);
                String value;
                try {
                    value = unquoteValue(line.substring(equalsSign + 1));
                } catch (IllegalArgumentException exception) {
                    errors.println("Warning: invalid value on line " + lineNumber + ".");
                    continue;
                }
                if (key.equals("type")) {
                    loaded += finishRecord(fields, errors, lineNumber);
                    fields.clear();
                }
                if (key.equals("type") || key.equals("title") || key.equals("start")
                        || key.equals("end") || key.equals("comment") || key.equals("location")) {
                    fields.put(key, value);
                } else {
                    errors.println("Warning: unknown file field on line " + lineNumber + ".");
                }
            }
            loaded += finishRecord(fields, errors, lineNumber);
        } catch (NoSuchFileException exception) {
            // First run: there is no input yet, but the normal save will create it.
        } catch (IOException exception) {
            errors.println("Warning: could not read activity file: " + exception.getMessage());
        }
        return loaded;
    }

    /**
     * Writes all existing and newly added activities to a reusable text file.
     * Each record starts with type and contains the fields of its subclass.
     * Times use the same year/month/day,hour:minute format understood by Time.
     *
     * @param filename destination file, which may not exist yet
     * @throws IOException if the directory or file cannot be written
     */
    public void saveActivities(Path filename) throws IOException {
        if (filename == null) {
            throw new IllegalArgumentException("Filename cannot be null.");
        }
        Path parent = filename.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(filename, StandardCharsets.UTF_8)) {
            for (Activity activity : activities) {
                writer.write("type = " + quoteValue(activity.getType()));
                writer.newLine();
                writer.write("title = " + quoteValue(activity.getTitle()));
                writer.newLine();
                writer.write("start = " + quoteValue(fileTime(activity.getStartingTime())));
                writer.newLine();
                writer.write("end = " + quoteValue(fileTime(activity.getEndingTime())));
                writer.newLine();
                writer.write("comment = " + quoteValue(activity.getComment()));
                writer.newLine();
                if (activity instanceof OtherActivity) {
                    writer.write("location = "
                            + quoteValue(((OtherActivity) activity).getLocation()));
                    writer.newLine();
                }
                writer.newLine();
            }
        }
    }

    /**
     * Makes a compact time for file storage without changing the standard
     * human-facing Time.toString() format used in search results.
     *
     * @param time value to format
     * @return year/month/day,hour:minute text
     */
    private static String fileTime(Time time) {
        return String.format(Locale.ROOT, "%d/%d/%d,%d:%02d", time.getYear(),
                time.getMonth(), time.getDay(), time.getHour(), time.getMinute());
    }

    /**
     * Prints a prompt and obtains exactly one line from the user's stream.
     *
     * @param input input Scanner
     * @param output prompt destination
     * @param prompt prompt text
     * @return user-supplied line
     */
    private static String readLine(Scanner input, PrintStream output, String prompt) {
        output.print(prompt);
        output.flush();
        return input.nextLine();
    }

    /**
     * Repeats the same type prompt from Assignment One until a valid type
     * is provided, optionally accepting blank for a search across all types.
     *
     * @param input input Scanner
     * @param output prompt destination
     * @param allowBlank whether a blank type is allowed
     * @return normalized type
     */
    private static String readType(Scanner input, PrintStream output, boolean allowBlank) {
        String prompt = allowBlank
                ? "Activity type: home (h), school (s), other (o) [blank = all]: "
                : "Activity type: home (h), school (s), other (o): ";
        while (true) {
            String type = readLine(input, output, prompt);
            try {
                return normalizeType(type, allowBlank);
            } catch (IllegalArgumentException exception) {
                output.println(exception.getMessage());
            }
        }
    }

    /**
     * Requests a mandatory title or location and rejects empty input.
     *
     * @param input input Scanner
     * @param output prompt destination
     * @param field displayed field name
     * @return trimmed nonblank user input
     */
    private static String readRequiredText(Scanner input, PrintStream output, String field) {
        while (true) {
            String text = readLine(input, output, field + ": ");
            if (!text.isBlank()) {
                return text.strip();
            }
            output.println(field + " cannot be blank. Try again.");
        }
    }

    /**
     * Requests a validated time, with optional blank for an open search bound.
     *
     * @param input input Scanner
     * @param output prompt destination
     * @param field name of the time field
     * @param allowBlank whether the user may omit this time
     * @return validated Time or null for no bound
     */
    private static Time readTime(Scanner input, PrintStream output,
            String field, boolean allowBlank) {
        String prompt = field + " (year/month/day, hour:minute)"
                + (allowBlank ? " [blank = open]: " : ": ");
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

    /**
     * Repeats invalid ending times while preserving the already-entered start.
     *
     * @param input input Scanner
     * @param output prompt destination
     * @param start selected starting time, possibly null for search
     * @param allowBlank whether no ending bound is permitted
     * @return validated ending time or null
     */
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

    /**
     * Prompts for and validates one complete activity before adding it.
     * No index or ArrayList modification is made on incomplete inputs.
     *
     * @param input user's Scanner
     * @param output prompt destination
     */
    private void addFromInput(Scanner input, PrintStream output) {
        String type = readType(input, output, false);
        String title = readRequiredText(input, output, "Title");
        Time start = readTime(input, output, "Starting time", false);
        Time end = readEndingTime(input, output, start, false);
        String comment = readLine(input, output, "Comment [optional]: ");

        Activity activity;
        if (type.equals("home")) {
            activity = new HomeActivity(title, start, end, comment);
        } else if (type.equals("school")) {
            activity = new SchoolActivity(title, start, end, comment);
        } else {
            String location = readRequiredText(input, output, "Location");
            activity = new OtherActivity(title, start, end, comment, location);
        }
        addActivity(activity);
        output.println("Activity added.");
    }

    /**
     * Gathers optional search filters and displays all matching activities.
     *
     * @param input user's Scanner
     * @param output prompt destination
     */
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
        output.print(searchActivities(type, keywords, start, end));
    }

    /**
     * Runs the same add, search, quit command loop as Assignment One.
     * Upper/lowercase and surrounding spaces are ignored for commands, but
     * unsupported commands such as exit or bye are rejected. Streams remain open.
     *
     * @param source input source
     * @param output destination for prompts and search results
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
     * Accepts the activity file from argv[0], loads its activities, runs the
     * interactive planner, and writes all activities when the session ends.
     * A missing input file is treated as an empty planner on its first run.
     *
     * @param args exactly one file path for both input and output
     */
    public static void main(String[] args) {
        if (args.length != 1 || args[0].isBlank()) {
            System.err.println("Usage: java dayplanner.DayPlanner <filename>");
            return;
        }
        Path file = Path.of(args[0]);
        DayPlanner planner = new DayPlanner();
        planner.loadActivities(file, System.err);
        try {
            planner.run(System.in, System.out);
        } finally {
            try {
                planner.saveActivities(file);
            } catch (IOException exception) {
                System.err.println("Error: could not save activity file: "
                        + exception.getMessage());
            }
        }
    }
}
