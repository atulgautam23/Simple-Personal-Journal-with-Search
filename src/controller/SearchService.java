package controller;
import java.util.*;
import model.JournalEntry;

public class SearchService {

    private HashMap<String, List<JournalEntry>> searchMap = new HashMap<>();

    public void indexEntry(JournalEntry entry) {
        indexText(entry.title, entry);
        indexText(entry.content, entry);
    }

    private void indexText(String text, JournalEntry entry) {
        String[] words = text.toLowerCase().split(" ");
        for (String word : words) {
            searchMap.putIfAbsent(word, new ArrayList<>());
            searchMap.get(word).add(entry);
        }
    }

    public void search(String keyword) {
        keyword = keyword.toLowerCase();
        if (searchMap.containsKey(keyword)) {
            for (JournalEntry entry : searchMap.get(keyword)) {
                System.out.println("\n" + entry);
            }
        } else {
            System.out.println("No matching entry found.");
        }
    }
}
