import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/** Stores captains and notices separately from the console user interface. */
public class NoticeBoard {
    private final ArrayList<Captain> captains = new ArrayList<>();
    private final ArrayList<Notice> notices = new ArrayList<>();
    private final HashMap<String, ArrayList<Integer>> handleIndex = new HashMap<>();
    private int nextId = 1;

    /** Registers a captain, rejecting case-insensitive duplicate handles. */
    public Captain addCaptain(String fullName, String handle) throws InvalidCaptainException {
        Captain captain = new Captain(fullName, handle);
        String key = captain.getHandle();

        if (findCaptain(key) != null) {
            throw new InvalidCaptainException("The handle @" + key + " is already registered.");
        }

        captains.add(captain);
        handleIndex.put(key, new ArrayList<Integer>());
        return captain;
    }

    /** Finds a captain by handle, without considering letter case. */
    public Captain findCaptain(String handle) {
        if (handle == null) {
            return null;
        }

        String normalized = handle.trim().toLowerCase(Locale.ROOT);

        for (Captain captain : captains) {
            if (captain.getHandle().equals(normalized)) {
                return captain;
            }
        }

        return null;
    }

    /**
     * Creates and stores a valid notice, then indexes its array position.
     * Failed notice construction leaves the board and index unchanged.
     */
    public TextNotice addTextNotice(String handle, String title, String body) throws InvalidNoticeException {
        Captain captain = findCaptain(handle);

        if (captain == null) {
            throw new InvalidNoticeException("The captain's handle is not registered.");
        }

        TextNotice notice = new TextNotice(nextId, title, body, captain);
        int position = notices.size();
        notices.add(notice);
        handleIndex.computeIfAbsent(captain.getHandle(), key -> new ArrayList<Integer>()).add(position);
        nextId++;
        return notice;
    }

    /** Returns all notices in posting order. */
    public ArrayList<Notice> getAllNotices() {
        return new ArrayList<Notice>(notices);
    }

    /**
     * Returns only the specified captain's notices in posting order.
     * It visits the indices in handleIndex rather than scanning all notices.
     */
    public ArrayList<Notice> getNoticesByHandle(String handle) {
        ArrayList<Notice> results = new ArrayList<>();
        
        if (handle == null) {
            return results;
        }

        ArrayList<Integer> positions = handleIndex.get(handle.trim().toLowerCase(Locale.ROOT));
        if (positions == null) {
            return results;
        }

        for (int position : positions) {
            results.add(notices.get(position));
        }

        return results;
    }

    /** Returns the actual index field, as required by the lab's tests. */
    public HashMap<String, ArrayList<Integer>> getHandleIndex() {
        return handleIndex;
    }
}
