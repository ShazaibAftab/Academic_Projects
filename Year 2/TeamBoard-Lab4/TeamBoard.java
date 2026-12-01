/*
 * CIS*2430 - Lab Exercise 4, Fall 2026
 * Name: Shazaib Aftab
 *
 * Compile from the folder containing these .java files:
 *   javac *.java
 * Run the program:
 *   java TeamBoard
 * Build the executable JAR after compiling (one command, on one line):
 *   jar cfe TeamBoard.jar TeamBoard TeamBoard.class Captain.class Notice.class TextNotice.class NoticeBoard.class InputHelper.class InvalidCaptainException.class InvalidNoticeException.class
 * Run the JAR:
 *   java -jar TeamBoard.jar
 */

import java.util.ArrayList;
import java.util.Scanner;

/** The console application for adding captains and text notices. */
public class TeamBoard {
    private static void printMenu() {
        System.out.println("(1) Create new captain");
        System.out.println("(2) Create new notice");
        System.out.println("(3) View all notices");
        System.out.println("(4) View all notices with a given handle");
        System.out.println("(5) End Program");
    }

    /** Uses one shared Scanner so input lines are not accidentally skipped. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        NoticeBoard board = new NoticeBoard();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = InputHelper.readInt(in, "Enter your choice: ", 1, 5);

            switch (choice) {
                case 1: {
                    // Collect both fields before attempting validation.
                    String fullName = InputHelper.readLine(in, "Full name: ");
                    String handle = InputHelper.readLine(in, "Handle (leave blank for default): ");

                    try {
                        Captain captain = board.addCaptain(fullName, handle);
                        System.out.println("Registered @" + captain.getHandle() + ".");
                    }
                    catch (InvalidCaptainException exception) {
                        System.out.println("Error: " + exception.getMessage());
                    }
                    break;
                }
                case 2: {
                    // Even an unregistered handle must not skip the title/body prompts.
                    String handle = InputHelper.readLine(in, "Captain handle: ");
                    String title = InputHelper.readLine(in, "Title: ");
                    String body = InputHelper.readLine(in, "Body: ");

                    try {
                        TextNotice notice = board.addTextNotice(handle, title, body);
                        System.out.println("Created Notice #" + notice.getId() + ".");
                    }
                    catch (InvalidNoticeException exception) {
                        System.out.println("Error: " + exception.getMessage());
                    }
                    break;
                }
                case 3: {
                    ArrayList<Notice> all = board.getAllNotices();

                    if (all.isEmpty()) {
                        System.out.println("No notices available.");
                    }

                    for (Notice notice : all) {
                        System.out.println(notice);
                    }
                    break;
                }
                case 4: {
                    String handle = InputHelper.readLine(in, "Captain handle: ");
                    ArrayList<Notice> found = board.getNoticesByHandle(handle);

                    if (found.isEmpty()) {
                        System.out.println("No notices found for that handle.");
                    }
                    
                    for (Notice notice : found) {
                        System.out.println(notice);
                    }
                    break;
                }
                case 5:
                    running = false;
                    break;
                default:
                    // readInt guarantees the option is between 1 and 5.
                    break;
            }
        }
    }
}
