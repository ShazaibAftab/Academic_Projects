package lab1;
import java.util.Scanner;

public class TeamBoard {
    private static int parseInt(String input) {
        try { // This method is used to parse an integer from a string input. If the input is not a valid integer, it returns -1.
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            String[] noticeBoard = new String[10];
            int noticeCount = 0;

            while (true) {
                System.out.println("(1) Post new notice");
                System.out.println("(2) Print all notices");
                System.out.println("(3) Print all notices in reverse order");
                System.out.println("(4) Print number of notices posted so far");
                System.out.println("(5) Search for a captain's name and print all notices they have posted");
                System.out.println("(6) Print the total number of digits across all notices");
                System.out.println("(7) Perform a search of notices containing a given word (case sensitive)");
                System.out.println("(8) Perform a search of notices containing a given word (case insensitive)");
                System.out.println("(9) End Program");
                int choice = parseInt(scn.nextLine());
                
                switch (choice) {
                    case 1:
                        if (noticeCount == noticeBoard.length) {
                            System.out.println("The noticeboard is full. The new notice was not posted.");
                            break;
                        }

                        System.out.println("Enter the captain's name: ");
                        String captainName = scn.nextLine();
                        System.out.println("Enter the notice to be posted: ");
                        String notice = scn.nextLine();

                        noticeBoard[noticeCount] = captainName + " posts: " + notice;
                        noticeCount++;
                        System.out.println();
                        break;

                    case 2:
                        for (int i = 0; i < noticeCount; i++) {
                            System.out.println(noticeBoard[i]);
                        }
                        
                        System.out.println();
                        break;

                    case 3:
                        for (int i = noticeCount - 1; i >= 0; i--) {
                            System.out.println(noticeBoard[i]);
                        }

                        System.out.println();
                        break;

                    case 4:
                        System.out.println("Number of notices posted so far: " + noticeCount);
                        System.out.println();
                        break;

                    case 5:
                        System.out.println("Enter the captain's name: ");
                        captainName = scn.nextLine();

                        for (int i = 0; i < noticeCount; i++) {
                            if (noticeBoard[i].regionMatches(true, 0, captainName + " posts: ", 0,
                                    captainName.length() + 8)) {
                                System.out.println(noticeBoard[i]);
                            }
                        }
                        
                        System.out.println();
                        break;

                    case 6:
                        int digitCount = 0;

                        for (int i = 0; i < noticeCount; i++) {
                            String noticeText = noticeBoard[i].substring(noticeBoard[i].indexOf(": ") + 2);
                            
                            for (char c : noticeText.toCharArray()) {
                                if (c >= '0' && c <= '9') {
                                    digitCount++;
                                }
                            }
                        }

                        System.out.println("Total number of digits across all notices: " + digitCount);
                        System.out.println();
                        break;

                    case 7:
                        System.out.println("Enter the word to search for (case sensitive): ");
                        String searchWordCS = scn.nextLine();

                        for (int i = 0; i < noticeCount; i++) {
                            if (noticeBoard[i].contains(searchWordCS)) {
                                System.out.println(noticeBoard[i]);
                            }
                        }
                        
                        System.out.println();
                        break;

                    case 8:
                        System.out.println("Enter the word to search for (case insensitive): ");
                        String searchWordCI = scn.nextLine().toLowerCase();

                        for (int i = 0; i < noticeCount; i++) {
                            if (noticeBoard[i].toLowerCase().contains(searchWordCI)) {
                                System.out.println(noticeBoard[i]);
                            }
                        }

                        System.out.println();
                        break;

                    case 9:
                        System.out.println();
                        return;

                    default:
                        System.out.println("Invalid option. Please try again.");
                        System.out.println();
                        break;
                }
            }
        }
    }
}
