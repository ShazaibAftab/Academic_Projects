package teamboard;

import java.util.ArrayList;

public class AvailabilityPoll extends Notice {
    public static class TimeSlot {
        private final String text;
        private int count;

        public TimeSlot(String text, int count) {
            this.text = text.trim();
            this.count = count;
        }

        public String getText() { return text; }
        public int getCount() { return count; }
        public void signUp() { count++; }
    }

    private final ArrayList<TimeSlot> slots = new ArrayList<>();

    public AvailabilityPoll(int id, String title, Captain createdBy) {
        super(id, title, createdBy);
    }

    public void addSlot(String text, int count) {
        slots.add(new TimeSlot(text, count));
    }

    public ArrayList<TimeSlot> getSlots() { return slots; }

    public boolean signUp(int choice) {
        if (choice < 1 || choice > slots.size()) return false;
        slots.get(choice - 1).signUp();
        return true;
    }

    public void printNumberedSlots() {
        for (int i = 0; i < slots.size(); i++) {
            TimeSlot slot = slots.get(i);
            System.out.println("(" + (i + 1) + ") " + slot.getText() + ": " + slot.getCount());
        }
    }

    @Override
    protected void printContent() {
        for (TimeSlot slot : slots) {
            System.out.println(slot.getText() + ": " + slot.getCount());
        }
    }

    @Override
    public boolean matchesKeyword(String keyword) {
        if (super.matchesKeyword(keyword)) return true;
        for (TimeSlot slot : slots) {
            if (containsWord(slot.getText(), keyword)) return true;
        }
        return false;
    }
}
