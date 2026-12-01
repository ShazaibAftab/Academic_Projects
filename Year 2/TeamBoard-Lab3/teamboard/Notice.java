package teamboard;

public abstract class Notice {
    private final int id;
    private final String title;
    private final Captain createdBy;

    public Notice(int id, String title, Captain createdBy) {
        this.id = id;
        this.title = title;
        this.createdBy = createdBy;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public Captain getCreatedBy() { return createdBy; }

    public void printNotice() {
        System.out.println("Notice #" + id);
        System.out.println("Posted By: " + createdBy.getFullName() + " (@" + createdBy.getHandle() + ")");
        System.out.println("Title: " + title);
        printContent();
    }

    protected abstract void printContent();

    public boolean matchesKeyword(String keyword) {
        return containsWord(title, keyword);
    }

    protected static boolean containsWord(String text, String keyword) {
        for (String word : text.split("[^\\p{Alnum}]+")) {
            if (word.equalsIgnoreCase(keyword)) return true;
        }
        return false;
    }
}
