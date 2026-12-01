// Shazaib Aftab
// Array2D Lab 4
// November 24th, 2024

import java.util.Scanner;

public class Array2D
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = Integer.parseInt(scn.nextLine());
        System.out.print("Enter number of columns: ");
        int columns = Integer.parseInt(scn.nextLine());
        int[][] array2D = new int[rows][columns];
        
        System.out.println("Enter the values for the matrix:");

        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < columns; j++)
            {
                System.out.print("Enter value for position [" + i + "][" + j + "]: ");
                array2D[i][j] = scn.nextInt();
            }
        }

        System.out.println("\nThe matrix you entered is:");
        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < columns; j++)
            {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println();
        }

        int sum = sum2DArray(array2D);
        System.out.println("\nThe sum of all values in the matrix is: " + sum);

        scn.close();
    }
    private static int sum2DArray(int[][] array2D)
    {
        int sum = 0;

        for (int i = 0; i < array2D.length; i++)
        {
            for (int j = 0; j < array2D[i].length; j++)
            {
                sum += array2D[i][j];
            }
        }
        return sum;
    }
}