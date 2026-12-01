import java.util.Scanner;
import java.util.Random;

public class BubbleSort
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("How many rows do you want the array to have?");
            int rows = Integer.parseInt(scn.nextLine());
            System.out.println("How many columns do you want the array to have?");
            int cols = Integer.parseInt(scn.nextLine());
            System.out.println("What do you want to set as the maximum random number for the array?");
            int rndNum = Integer.parseInt(scn.nextLine());
            int[][] arr = new int[rows][cols];

            System.out.print("\nHere is your sorted 2D array:");
            SortResult result = bubbleSort(arr, rndNum);
            printArray(arr);

            System.out.println("\n\nNumber of swaps: " + result.getSwaps());
            System.out.println("Number of comparisons: " + result.getComparisons());

            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    public static SortResult bubbleSort(int[][] arr, int rndNum)
    {
        Random rnd = new Random();

        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                arr[i][j] = rnd.nextInt(rndNum);
            }
        }

        int temp;
        int swaps = 0;
        int comparisons = 0;

        for (int[] row : arr)
        {
            for (int i = 0; i < row.length - 1; i++)
            {
                for (int j = 0; j < row.length - i - 1; j++)
                {
                    comparisons++;
                    if (row[j] > row[j + 1])
                    {
                        temp = row[j];
                        row[j] = row[j + 1];
                        row[j + 1] = temp;
                        swaps++;
                    }
                }
            }
        }
        return new SortResult(swaps, comparisons);
    }
    public static void printArray(int[][] arr)
    {
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println();

            for (int j = 0; j < arr[i].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
        }
    }
}