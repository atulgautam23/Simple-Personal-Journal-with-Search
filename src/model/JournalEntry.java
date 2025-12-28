package model;

public class JournalEntry {

    public String title;
    public String content;

    public JournalEntry(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public String toString() {
        return "Title: " + title + "\nContent: " + content;
    }
}
