package controller;

import java.util.*;
import model.JournalEntry;

public class JournalManager {

    private Stack<JournalEntry> stack = new Stack<>();
    private Queue<JournalEntry> queue = new LinkedList<>();
    private SearchService searchService = new SearchService();

    // Dummy data loader
    public void loadDummyData() {
        addEntry("First Day", "Today I started my data structure project");
        addEntry("Exam Preparation", "I studied stack queue and hashmap");
        addEntry("Feeling Happy", "I am happy with my java project progress");
    }

    public void addEntry(String title, String content) {
        JournalEntry entry = new JournalEntry(title, content);
        stack.push(entry);
        queue.add(entry);
        searchService.indexEntry(entry);
        System.out.println("Entry added successfully.");
    }

    public void viewAllEntries() {
        if (queue.isEmpty()) {
            System.out.println("No entries available.");
            return;
        }
        for (JournalEntry entry : queue) {
            System.out.println("\n" + entry);
        }
    }

    public void viewRecentEntry() {
        if (stack.isEmpty()) {
            System.out.println("No entries available.");
            return;
        }
        System.out.println("\nMost Recent Entry:");
        System.out.println(stack.peek());
    }

    public void deleteRecentEntry() {
        if (stack.isEmpty()) {
            System.out.println("No entry to delete.");
            return;
        }
        JournalEntry removed = stack.pop();
        queue.remove(removed);
        System.out.println("Most recent entry deleted.");
    }

    public void searchEntry(String keyword) {
        searchService.search(keyword);
    }

    public void countEntries() {
        System.out.println("Total entries: " + queue.size());
    }
}
