public class Books
{
    private int bookId;
    private int quantity;
    private int price;

    // Constructor initializes book ID, starting quantity, and price based on book ID.
    public Books(int bookId, int initialQuantity)
    {
        this.bookId = bookId;
        this.quantity = initialQuantity;
        this.price = Price(bookId); // Sets price based on the book ID.
    }

    // Sets the initial quantity of books based on book ID.
    public int initialQuantity(int bookId)
    {
        switch (bookId)
        {
            case 1: return 5;
            case 2: return 10;
            case 3: return 15;
            case 4: return 20;
            case 5: return 25;
            case 6: return 30;
            default: return 0;
        }
    }

    // Returns the adjusted quantity of books currently available.
    public int adjustedQuantity()
    {
        return quantity;
    }

    // Determines the price based on book ID, which is set during object creation.
    public int Price(int bookId)
    {
        switch (bookId)
        {
            case 1: return price = 1;
            case 2: return price = 2;
            case 3: return price = 3;
            case 4: return price = 4;
            case 5: return price = 5;
            case 6: return price = 6;
            default: return 0;
        }
    }

    // Prints a receipt detailing the checked-out books, quantities, and total cost.
    public static void printReceipt(int[] CheckedOutBooks, Books[] books)
    {
        System.out.println("\nHere is your receipt:");
        double totalAmount = 0.0;

        // Iterates over each book in CheckedOutBooks to compute quantities and cost.
        for (int i = 0; i < CheckedOutBooks.length; i++)
        {
            int bookId = i + 1; // Book IDs start from 1 for printing consistency.
            int quantityCheckedOut = CheckedOutBooks[i]; // Quantity checked out for the current book.

            if (quantityCheckedOut > 0) // Only display books that were checked out.
            { 
                int price = books[i].Price(i + 1); // Fetches price from the corresponding book object.
                totalAmount += price * quantityCheckedOut; // Accumulates total cost for receipt.

                System.out.printf("Book ID: %d, Quantity: %d, Price per book: $%d\n", bookId, quantityCheckedOut, price);
            }
        }

        // Computes total cost with a tax (13%) and displays the final amount.
        System.out.printf("\nTotal Cost (with tax): $%.2f\n", (totalAmount * 0.13) + totalAmount);
        System.out.println("Thank you for checking out! Have a nice day!");
    }

    // Decreases the supply of a book by a specified amount, if enough stock is available.
    public void decreaseSupply(int amount)
    {
        if (amount > 0 && amount <= quantity) // Ensures sufficient stock before decreasing.
        {
            quantity -= amount;
        }
    }

    // Increases the supply of a book by a specified amount.
    public void increaseSupply(int amount)
    {
        if (amount > 0) // Restocking must also work when inventory is empty.
        {
            quantity += amount;
        }
    }
}