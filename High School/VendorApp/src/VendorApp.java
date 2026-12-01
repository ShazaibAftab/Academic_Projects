import java.io.*;
import java.util.Scanner;

public class VendorApp
{
    public static Scanner scn = new Scanner(System.in);
    private static Books[] books = new Books[6];
    private static int[] CheckedOutBooks = new int[6]; // Tracks quantities of each book checked out during the session
    public static int[] originalQuantities = {5, 10, 15, 20, 25, 30}; // Initial quantities for each book
    public static int BookIdRequested; // Stores the ID of the book the user wants to check out
    public static int BookAmountRequested; // Stores the quantity the user wants to check out
    public static double price; // Stores price based on BookIdRequested
    public static String ans; // User's answer to checkout prompt
    public static int next = 0; // Tracks user decision to continue or exit

    public static void main(String[] args) throws Exception
    {
        // Initialize book inventory with given quantities
        for (int i = 0; i < 6; i++)
        {
            books[i] = new Books(i + 1, originalQuantities[i]);
        }

        fileTransactions(); // Method to record file transactions (reading/writing data for revenue)

        while (true) // Main loop that allows repeated book checkouts
        {
            System.out.println("Hello, would you like to check out a book?");
            ans = scn.nextLine().toLowerCase();
    
            if (ans.equals("yes") || ans.equals("checkout") || ans.equals("check out"))
            {
                checkOut(); // Initiates checkout process if user agrees
            }
            else
            {
                System.out.println("Sorry we don't have that service here. Please choose a valid option or leave. (Enter check out or 1 to leave)");
                ans = scn.nextLine().toLowerCase();

                if (ans.equals("1"))
                {
                    System.out.println("Have a nice day!");
                    System.exit(0); // Exits program if user chooses to leave
                }
                else if (ans.equals("checkout") || ans.equals("check out"))
                {
                    checkOut(); // Start checkout for the requested command.
                    continue;
                }
                else
                {
                    System.out.println("I'll assume you want to leave. Have a nice day!");
                    System.exit(0); // Default exit for unrecognized input
                }
            }
        }
    }

    // Method to manage the checkout process
    public static void checkOut()
    {
        while (true)
        {
            System.out.println("What book ID would you like to check out? We have 6 different items.");
            BookIdRequested = Integer.parseInt(scn.nextLine()); // Retrieves book ID from user input

            if (BookIdRequested >=1 && BookIdRequested <= 6) // Validates that book ID is within range
            {
                Books chosenBook = books[BookIdRequested - 1]; // Selects the book object based on ID
                System.out.printf("How many books would you like to check out? There are currently %d books left out of %d.", chosenBook.adjustedQuantity(), chosenBook.initialQuantity(BookIdRequested));
                System.out.println();
                BookAmountRequested = Integer.parseInt(scn.nextLine()); // Gets the desired quantity from user
                
                if (BookAmountRequested <= 0)
                {
                    System.out.println("Please request a positive number of books.");
                    continue;
                }
                if (BookAmountRequested > chosenBook.adjustedQuantity()) // Checks if there is enough stock
                {
                    System.out.println("Sorry that item has run out of stock or we do not have enough of that item to match your needs. What would you like to do next? (Enter 0 to back to start, 1 to leave, and 2 to check out again)");
                    next = Integer.parseInt(scn.nextLine());
            
                    if (next == 0)
                    {
                        break; // Returns to the main loop
                    }
                    else if (next == 1)
                    {
                        scn.close();
                        System.exit(0); // Exits program if user chooses to leave
                    }
                    else if (next == 2)
                    {
                        continue; // Restarts the checkout process for another attempt
                    }
                    else
                    {
                        System.out.println("I'll just assume you want to leave. Have a nice day!");
                        scn.close();
                        System.exit(0); // Exits by default for invalid input
                    }
                }
                else if (BookAmountRequested <= chosenBook.adjustedQuantity()) // Confirms stock sufficiency
                {
                    chosenBook.decreaseSupply(BookAmountRequested); // Deducts requested amount from stock
                    CheckedOutBooks[BookIdRequested - 1] += BookAmountRequested; // Records checkout quantity
                
                    price = BookIdRequested * BookAmountRequested; // Calculates price for checked out books
                    System.out.printf("You have checked out %d books of Book ID %d. Would you like to check out more books or leave? (Enter 0 to back to start, 1 to leave, and 2 to check out again)", BookAmountRequested, BookIdRequested);
                    System.out.println();
                    next = Integer.parseInt(scn.nextLine());
                            
                    if (next == 0)
                    {
                        break; // Returns to the main loop if user chooses
                    }
                    else if (next == 1)
                    {
                        System.out.println("Before you go, would you like a receipt? (Enter 1 if yes, otherwise enter any other input to leave.)");
                        next = Integer.parseInt(scn.nextLine());

                        if (next == 1)
                        {
                            Books.printReceipt(CheckedOutBooks, books); // Prints receipt if requested
                            scn.close();
                            System.exit(0);
                        }
                        else
                        {
                            scn.close();
                            System.exit(0); // Exits if user doesn't want a receipt
                        }
                    }
                    else if (next == 2)
                    {
                        continue; // Allows user to continue checking out more books
                    }
                    else
                    {
                        System.out.println("I'll assume you want to leave.");
                        Books.printReceipt(CheckedOutBooks, books); // Prints receipt as default action
                        scn.close();
                        System.exit(0); // Exits program after receipt
                    }
                }
                else
                {
                    System.out.println("Sorry, we don't have that item here. Please enter a valid item.");
                    continue; // Prompts user to re-enter valid book ID
                }
            }
        }
    }

    // Manages transactions from Input and Output files for daily revenue tracking
    public static void fileTransactions()
    {
        try
        {
            BufferedReader InputTransactionFile = new BufferedReader(new FileReader("src/Input.txt"));
            BufferedWriter OutputTransactionFile = new BufferedWriter(new FileWriter("src/Output.txt"));

            int totalRevenueFromFile = 0;
            int days = Integer.parseInt(InputTransactionFile.readLine());

            for (int day = 1; day <= days; day++)
            {
                String transactions = InputTransactionFile.readLine();
                int dailyRevenue = 0;

                Books[] tempBooks = new Books[books.length];

                for (int i = 0; i < books.length; i++)
                {
                    tempBooks[i] = new Books(i + 1, books[i].adjustedQuantity());
                }

                for (char bookChar : transactions.toCharArray())
                {
                    int BookIdReq = Character.getNumericValue(bookChar);

                    if (BookIdReq >= 1 && BookIdReq <= 6 && tempBooks[BookIdReq - 1].adjustedQuantity() > 0)
                    {
                        Books chosenBook = tempBooks[BookIdReq - 1];
                        dailyRevenue += chosenBook.Price(BookIdReq);
                        chosenBook.decreaseSupply(1);
                    }
                }

                totalRevenueFromFile += dailyRevenue;
                OutputTransactionFile.write("Day " + day + ": Revenue: $" + dailyRevenue + "\n");
            }

            OutputTransactionFile.write("Total Revenue: $" + totalRevenueFromFile + "\n");
            OutputTransactionFile.close();
            InputTransactionFile.close();
        }
        catch (IOException e)
        {
            System.out.println("An error occurred while processing the file.");
            e.printStackTrace();
        }
    }
}