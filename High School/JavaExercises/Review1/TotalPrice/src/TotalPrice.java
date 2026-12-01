// Shazaib Aftab
// Starshape Review 1 Lab
// September 13th, 2024
// This program uses scanner and arraylist to read inputs and adds them to the arraylist to store the data of each item, which is then printed out like on a receipt.
import java.util.Scanner;
import java.util.ArrayList;

public class TotalPrice
{
    public static void main(String[] args) throws Exception
    {
        Scanner input = new Scanner(System.in);
        ArrayList<String> itemNames = new ArrayList<>();
        ArrayList<Double> itemPrices = new ArrayList<>();
        ArrayList<Integer> itemAmounts = new ArrayList<>();
        double taxRate = 0.13;

        while (true)
        {
            System.out.println("What is the name of the item? (Input 'stop' if there are no more items)");
            String itemName = input.nextLine().toUpperCase();

            if (itemName.equals("STOP"))
            {
                break;
            }

            int itemAmount = 0;
            while (true)
            {
                System.out.println("How many " + itemName + " do you have?");

                if (input.hasNextInt())
                {
                    itemAmount = input.nextInt();
                    input.nextLine();
                    break;
                }
                else
                {
                    System.out.println("Invalid input. Please enter a valid integer.");
                    input.nextLine();
                }
            }

            double itemPrice = 0.0;
            
            while (true)
            {
                System.out.println("What is the price of the item?");

                if (input.hasNextDouble())
                {
                    itemPrice = input.nextDouble();
                    input.nextLine();
                    break;
                }
                else
                {
                    System.out.println("Invalid input. Please enter a valid number.");
                    input.nextLine();
                }
            }

            itemNames.add(itemName);
            itemAmounts.add(itemAmount);
            itemPrices.add(itemPrice);
        }

        double totalCost = 0.0;
        double totalTax = 0.0;

        for (int i = 0; i < itemNames.size(); i++)
        {
            double cost = itemPrices.get(i) * itemAmounts.get(i);
            double tax = cost * taxRate;
            totalCost += cost + tax;
            totalTax += tax;

            System.out.println("Item: " + itemNames.get(i));
            System.out.println("Price per item: $" + itemPrices.get(i));
            System.out.println("Quantity: " + itemAmounts.get(i));
            System.out.println("Subtotal: $" + cost);
            System.out.println("Tax: $" + tax);
            System.out.println();
        }

        System.out.println("Total Cost (including taxes): $" + totalCost);
        System.out.println("Total Taxes: $" + totalTax);

        input.close();
    }
}