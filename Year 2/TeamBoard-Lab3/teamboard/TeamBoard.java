/*
 * Name: Shazaib Aftab
 * CIS*2430 F26 - Lab Exercise Three
 *
 * Compile from the project root (Windows PowerShell or Linux terminal):
 *   javac teamboard/*.java
 * Run:
 *   java teamboard.TeamBoard cis2430
 * Build runnable JAR:
 *   jar cfe TeamBoard.jar teamboard.TeamBoard teamboard/*.class
 * Run JAR:
 *   java -jar TeamBoard.jar cis2430
 */
package teamboard;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;

public class TeamBoard {
    private final ArrayList<Captain> captains = new ArrayList<>();
    private final ArrayList<Notice> notices = new ArrayList<>();
    private final Scanner input = new Scanner(System.in);
    private int nextId = 1;
    private final Path savePath;

    public TeamBoard(String boardName) {
        savePath = Paths.get("teams", boardName + ".tboard");
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private Integer askInteger(String prompt) {
        String value = ask(prompt);
        try {
            return Integer.valueOf(value);
        } catch (NumberFormatException error) {
            return null;
        }
    }

    private Captain findCaptain(String handle) {
        for (Captain captain : captains) {
            if (captain.getHandle().equalsIgnoreCase(handle)) return captain;
        }
        return null;
    }

    private Notice findNotice(int id) {
        for (Notice notice : notices) {
            if (notice.getId() == id) return notice;
        }
        return null;
    }

    private void createCaptain() {
        String name = ask("Enter full name: ");
        if (name.isEmpty()) {
            System.out.println("A captain must have a name.");
            return;
        }

        String handle = ask("Enter handle (leave blank for first name): ");
        if (handle.isEmpty()) handle = name.split("\\s+")[0];
        handle = handle.toLowerCase(Locale.ROOT);

        if (!handle.matches("[A-Za-z0-9]+")) {
            System.out.println("Handle must be a single alphanumeric word.");
            return;
        }
        if (findCaptain(handle) != null) {
            System.out.println("A captain with that handle already exists.");
            return;
        }
        captains.add(new Captain(name, handle));
        System.out.println("Captain registered as @" + handle + ".");
    }

    private void createNotice() {
        String type = ask("Enter the notice type ('text', 'poll'): ").toLowerCase(Locale.ROOT);
        if (!type.equals("text") && !type.equals("poll")) {
            System.out.println("Invalid notice type.");
            return;
        }
        String handle = ask("Enter captain handle: ");
        Captain captain = findCaptain(handle);
        if (captain == null) {
            System.out.println("Captain is not registered and does not have permission to post.");
            return;
        }
        String title = ask("Enter title: ");
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        Notice notice;
        if (type.equals("text")) {
            String body = ask("Enter body: ");
            notice = new TextNotice(nextId, title, captain, body);
        } else {
            String line = ask("Enter time slots (e.g. Tue 7pm:3;Thu 9pm:5): ");
            AvailabilityPoll poll = new AvailabilityPoll(nextId, title, captain);
            if (line.isEmpty()) {
                System.out.println("A poll needs at least one time slot.");
                return;
            }
            for (String entry : line.split(";", -1)) {
                String trimmed = entry.trim();
                int colon = trimmed.lastIndexOf(':');
                if (colon < 1) {
                    System.out.println("Invalid slot. Use 'time description:count'.");
                    return;
                }
                String label = trimmed.substring(0, colon).trim();
                String countText = trimmed.substring(colon + 1).trim();
                try {
                    int count = Integer.parseInt(countText);
                    if (label.isEmpty() || count < 0) throw new NumberFormatException();
                    poll.addSlot(label, count);
                } catch (NumberFormatException error) {
                    System.out.println("Invalid slot count. Use a non-negative integer.");
                    return;
                }
            }
            notice = poll;
        }
        notices.add(notice);
        nextId++;
        System.out.println("Created notice #" + notice.getId() + ".");
    }

    private void viewAll() {
        if (notices.isEmpty()) System.out.println("No notices available.");
        for (Notice notice : notices) {
            notice.printNotice();
            System.out.println();
        }
    }

    private void viewByHandle() {
        String handle = ask("Enter captain handle: ");
        boolean found = false;
        for (Notice notice : notices) {
            if (notice.getCreatedBy().getHandle().equalsIgnoreCase(handle)) {
                notice.printNotice();
                System.out.println();
                found = true;
            }
        }
        if (!found) System.out.println("No notices found for that handle.");
    }

    private void viewByKeyword() {
        String keyword = ask("Enter keyword: ");
        if (!keyword.matches("[A-Za-z0-9]+")) {
            System.out.println("Enter a single alphanumeric keyword.");
            return;
        }
        boolean found = false;
        for (Notice notice : notices) {
            if (notice.matchesKeyword(keyword)) {
                notice.printNotice();
                System.out.println();
                found = true;
            }
        }
        if (!found) System.out.println("No notices found with that keyword.");
    }

    private void signUp() {
        Integer id = askInteger("Enter the id of the notice: ");
        Notice notice = id == null ? null : findNotice(id);
        if (!(notice instanceof AvailabilityPoll)) {
            System.out.println("That notice is not an availability poll. Returning to the main menu.");
            return;
        }
        AvailabilityPoll poll = (AvailabilityPoll) notice;
        poll.printNumberedSlots();
        Integer choice = askInteger("Choose a time slot: ");
        if (choice == null || !poll.signUp(choice)) {
            System.out.println("Invalid choice, please enter a number from 1 to " + poll.getSlots().size() + ".");
            return;
        }
        System.out.println("Signed up for " + poll.getSlots().get(choice - 1).getText() + ".");
    }

    // Encode free-form text so file separators never corrupt a saved record.
    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }

    private void save() {
        try {
            Files.createDirectories(savePath.getParent());
            try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(savePath, StandardCharsets.UTF_8))) {
                writer.println("TBOARD1");
                for (Captain captain : captains) {
                    writer.println("C|" + encode(captain.getHandle()) + "|" + encode(captain.getFullName()));
                }
                for (Notice notice : notices) {
                    String prefix = notice.getId() + "|" + encode(notice.getCreatedBy().getHandle()) + "|" + encode(notice.getTitle());
                    if (notice instanceof TextNotice) {
                        writer.println("T|" + prefix + "|" + encode(((TextNotice) notice).getBody()));
                    } else if (notice instanceof AvailabilityPoll) {
                        AvailabilityPoll poll = (AvailabilityPoll) notice;
                        StringBuilder record = new StringBuilder("P|" + prefix + "|" + poll.getSlots().size());
                        for (AvailabilityPoll.TimeSlot slot : poll.getSlots()) {
                            record.append('|').append(encode(slot.getText())).append('|').append(slot.getCount());
                        }
                        writer.println(record);
                    }
                }
                if (writer.checkError()) throw new IOException("Error writing the file.");
            }
            System.out.println("Noticeboard saved to " + savePath + ".");
        } catch (IOException error) {
            System.out.println("Could not save noticeboard: " + error.getMessage());
        }
    }

    private void load() {
        if (!Files.isRegularFile(savePath)) {
            System.out.println("No save file found. Starting a blank noticeboard.");
            return;
        }
        ArrayList<Captain> loadedCaptains = new ArrayList<>();
        ArrayList<Notice> loadedNotices = new ArrayList<>();
        HashSet<Integer> ids = new HashSet<>();
        int largestId = 0;
        try (BufferedReader reader = Files.newBufferedReader(savePath, StandardCharsets.UTF_8)) {
            if (!"TBOARD1".equals(reader.readLine())) throw new IOException("Unsupported save format.");
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts[0].equals("C") && parts.length == 3) {
                    String handle = decode(parts[1]);
                    String name = decode(parts[2]);
                    for (Captain existing : loadedCaptains) {
                        if (existing.getHandle().equalsIgnoreCase(handle)) throw new IOException("Duplicate captain handle.");
                    }
                    loadedCaptains.add(new Captain(name, handle));
                } else if ((parts[0].equals("T") && parts.length == 5) || (parts[0].equals("P") && parts.length >= 5)) {
                    int id = Integer.parseInt(parts[1]);
                    if (id < 1 || !ids.add(id)) throw new IOException("Duplicate or invalid notice ID.");
                    String handle = decode(parts[2]);
                    Captain captain = null;
                    for (Captain candidate : loadedCaptains) {
                        if (candidate.getHandle().equalsIgnoreCase(handle)) { captain = candidate; break; }
                    }
                    if (captain == null) throw new IOException("Unknown captain in notice.");
                    String title = decode(parts[3]);
                    Notice notice;
                    if (parts[0].equals("T")) {
                        notice = new TextNotice(id, title, captain, decode(parts[4]));
                    } else {
                        int slotCount = Integer.parseInt(parts[4]);
                        if (slotCount < 1 || parts.length != 5 + 2 * slotCount) throw new IOException("Invalid poll slot data.");
                        AvailabilityPoll poll = new AvailabilityPoll(id, title, captain);
                        for (int i = 0; i < slotCount; i++) {
                            String label = decode(parts[5 + i * 2]);
                            int count = Integer.parseInt(parts[6 + i * 2]);
                            if (count < 0) throw new IOException("Negative signup count.");
                            poll.addSlot(label, count);
                        }
                        notice = poll;
                    }
                    loadedNotices.add(notice);
                    largestId = Math.max(largestId, id);
                } else {
                    throw new IOException("Invalid record in save file.");
                }
            }
            if (largestId == Integer.MAX_VALUE) throw new IOException("Notice ID limit reached.");
            captains.clear();
            captains.addAll(loadedCaptains);
            notices.clear();
            notices.addAll(loadedNotices);
            nextId = largestId + 1;
            System.out.println("Loaded " + captains.size() + " captains and " + notices.size() + " notices from " + savePath + ".");
        } catch (IOException | IllegalArgumentException error) {
            System.out.println("Could not load save file; starting blank: " + error.getMessage());
        }
    }

    private void run() {
        while (true) {
            System.out.println("\n(1) Create new captain");
            System.out.println("(2) Create new notice");
            System.out.println("(3) View all notices");
            System.out.println("(4) Sign up for a time slot");
            System.out.println("(5) View all notices with a given handle");
            System.out.println("(6) View all notices with a given keyword");
            System.out.println("(7) Save Noticeboard");
            System.out.println("(8) End Program");
            Integer choice = askInteger("Enter your choice: ");
            if (choice == null) {
                System.out.println("Please enter a number from 1 to 8.");
                continue;
            }
            switch (choice) {
                case 1: createCaptain(); break;
                case 2: createNotice(); break;
                case 3: viewAll(); break;
                case 4: signUp(); break;
                case 5: viewByHandle(); break;
                case 6: viewByKeyword(); break;
                case 7: save(); break;
                case 8: System.out.println("Goodbye!"); return;
                default: System.out.println("Please enter a number from 1 to 8.");
            }
        }
    }

    public static void main(String[] args) {
        boolean hasName = args.length > 0 && args[0].matches("[A-Za-z0-9_-]+");
        String boardName = hasName ? args[0] : "cis2430";
        TeamBoard board = new TeamBoard(boardName);
        if (hasName) board.load();
        else System.out.println("No valid board name specified. Starting a blank noticeboard.");
        board.run();
    }
}
