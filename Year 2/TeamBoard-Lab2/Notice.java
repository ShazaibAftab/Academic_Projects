public class Notice {
    private final String title;
    private final String body;
    private final Captain captain;

    public Notice(String title, String body, Captain captain) {
        this.title = title;
        this.body = body;
        this.captain = captain;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public Captain getCaptain() {
        return captain;
    }

    public void print() {
        System.out.println("Posted By: " + captain.getFullName() + " (@" + captain.getHandle() + ")");
        System.out.println("Title: " + title);
        System.out.println(body);
    }
}
