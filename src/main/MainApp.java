package main;

import java.util.Scanner;
import controller.JournalManager;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        JournalManager jm = new JournalManager();

        // Load dummy data at startup
        jm.loadDummyData();

        while (true) {
            System.out.println("\n1. Add Entry");
            System.out.println("2. Search Entry");
            System.out.println("3. View All Entries");
            System.out.println("4. View Recent Entry");
            System.out.println("5. Delete Recent Entry");
            System.out.println("6. Count Entries");
            System.out.println("7. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter content: ");
                    String content = sc.nextLine();
                    jm.addEntry(title, content);
                    break;

                case 2:
                    System.out.print("Enter keyword: ");
                    jm.searchEntry(sc.nextLine());
                    break;

                case 3:
                    jm.viewAllEntries();
                    break;

                case 4:
                    jm.viewRecentEntry();
                    break;

                case 5:
                    jm.deleteRecentEntry();
                    break;

                case 6:
                    jm.countEntries();
                    break;

                default:
                    System.exit(0);
            }
        }
    }
}
