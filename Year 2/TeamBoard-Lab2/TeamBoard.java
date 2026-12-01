/*
 * Name: Shazaib Aftab
 * CIS*2430 F26 - Lab Exercise Two
 *
 * Compile: javac TeamBoard.java Captain.java Notice.java
 * Run: java TeamBoard
 */

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class TeamBoard {
    private static final ArrayList<Captain> captains = new ArrayList<>();
    private static final ArrayList<Notice> notices = new ArrayList<>();
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    createCaptain();
                    break;
                case "2":
                    createNotice();
                    break;
                case "3":
                    viewAllNotices();
                    break;
                case "4":
                    viewByHandle();
                    break;
                case "5":
                    viewByKeyword();
                    break;
                case "6":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1 through 6.");
            }
            System.out.println();
        }
        input.close();
    }

    private static void printMenu() {
        System.out.println("(1) Create new captain");
        System.out.println("(2) Create new notice");
        System.out.println("(3) View all notices");
        System.out.println("(4) View all notices with a given handle");
        System.out.println("(5) View all notices with a given keyword");
        System.out.println("(6) End Program");
        System.out.print("Choose an option: ");
    }

    private static Captain findCaptain(String handle) {
        String normalized = handle.trim().toLowerCase(Locale.ROOT);
        
        for (Captain captain : captains) {
            if (captain.getHandle().equals(normalized)) {
                return captain;
            }
        }
        return null;
    }

    private static void createCaptain() {
        System.out.print("Enter full name: ");
        String fullName = input.nextLine().trim();
        
        if (fullName.isEmpty()) {
            System.out.println("Full name cannot be empty.");
            return;
        }

        System.out.print("Enter handle (optional): ");
        String handle = input.nextLine().trim().toLowerCase(Locale.ROOT);
        
        if (handle.isEmpty()) {
            handle = fullName.split("\\s+")[0].toLowerCase(Locale.ROOT);
        }
        
        if (!handle.matches("[A-Za-z0-9]+")) {
            System.out.println("Handle must be one alphanumeric word.");
            return;
        }
        
        if (findCaptain(handle) != null) {
            System.out.println("A captain with that handle already exists.");
            return;
        }

        captains.add(new Captain(fullName, handle));
        System.out.println("Captain registered: " + fullName + " (@" + handle + ")");
    }

    private static void createNotice() {
        System.out.print("Enter captain handle: ");
        String handle = input.nextLine().trim();
        Captain captain = findCaptain(handle);
        
        if (captain == null) {
            System.out.println("Permission denied: captain is not registered.");
            return;
        }

        System.out.print("Enter notice title: ");
        String title = input.nextLine();
        System.out.print("Enter notice body: ");
        String body = input.nextLine();

        notices.add(new Notice(title, body, captain));
        System.out.println("Notice posted successfully.");
    }

    private static void viewAllNotices() {
        int shown = 0;
        
        for (Notice notice : notices) {
            printNotice(notice);
            shown++;
        }
        
        if (shown == 0) {
            System.out.println("No notices found.");
        }
    }

    private static void viewByHandle() {
        System.out.print("Enter captain handle: ");
        String handle = input.nextLine().trim().toLowerCase(Locale.ROOT);
        int shown = 0;
        
        for (Notice notice : notices) {
            if (notice.getCaptain().getHandle().equals(handle)) {
                printNotice(notice);
                shown++;
            }
        }
        
        if (shown == 0) {
            System.out.println("No notices found for that handle.");
        }
    }

    private static void viewByKeyword() {
        System.out.print("Enter keyword: ");
        String keyword = input.nextLine().trim();
        
        if (!keyword.matches("[A-Za-z0-9]+")) {
            System.out.println("Keyword must be one alphanumeric word.");
            return;
        }

        int shown = 0;
        for (Notice notice : notices) {
            if (containsWord(notice.getTitle(), keyword) || containsWord(notice.getBody(), keyword)) {
                printNotice(notice);
                shown++;
            }
        }
        
        if (shown == 0) {
            System.out.println("No notices found with that keyword.");
        }
    }

    private static boolean containsWord(String text, String keyword) {
        // Match whole alphanumeric words, ignoring case, in title or body.
        String[] words = text.split("[^A-Za-z0-9]+");
        
        for (String word : words) {
            if (word.equalsIgnoreCase(keyword)) {
                return true;
            }
        }
        return false;
    }

    private static void printNotice(Notice notice) {
        notice.print();
        System.out.println();
    }
}
