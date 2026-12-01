import java.util.Scanner;

public class BinarySearch
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';
        int[][] num =
        {
            {5, 16, 7, 8},
            {25, 46, 67, 88},
            {79, 110, 121, 12}
        };

        for (int[] row : num) java.util.Arrays.sort(row);

        while (choice == 'y')
        {
            printArrayRow(num);
            System.out.println("\nEnter a number you want to search for:");
            int input = Integer.parseInt(scn.nextLine());

            int[] searchRes = binarySearch(num, input);

            if (searchRes[0] != -1)
            {
                System.out.println(input + " was found at row " + (searchRes[0] + 1) + " and at column " + (searchRes[1] + 1) + ".");
            }
            else
            {
                System.out.println(input + " is not in the array.");
            }

            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    public static int[] binarySearch(int[][] arr, int search)
    {
        for (int row = 0; row < arr.length; row++)
        {
            int col = java.util.Arrays.binarySearch(arr[row], search);
            if (col >= 0) return new int[]{row, col};
        }
        return new int[]{-1, -1};
    }
    public static void printArrayRow(int[][] arr)
    {
        System.out.println();

        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}
