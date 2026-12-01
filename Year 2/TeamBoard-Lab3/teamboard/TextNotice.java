package teamboard;

public class TextNotice extends Notice {
    private final String body;

    public TextNotice(int id, String title, Captain createdBy, String body) {
        super(id, title, createdBy);
        this.body = body;
    }

    public String getBody() { return body; }

    @Override
    protected void printContent() {
        System.out.println(body);
    }

    @Override
    public boolean matchesKeyword(String keyword) {
        return super.matchesKeyword(keyword) || containsWord(body, keyword);
    }
}
