// Shazaib Aftab
// Array2D_V2 Lab 4
// November 24th, 2024

import java.util.Scanner;

public class Array2D_V2
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = Integer.parseInt(scn.nextLine());
        System.out.print("Enter number of columns: ");
        int columns = Integer.parseInt(scn.nextLine());
        
        System.out.println("Choose data type for array (1 for int, 2 for double, 3 for String): ");
        int dataTypeChoice = Integer.parseInt(scn.nextLine());

        if (dataTypeChoice == 1)
        {
            int[][] int2Darray = new int[rows][columns];

            System.out.println("Enter integer values for the matrix:");

            for (int i = 0; i < rows; i++)
            {
                for (int j = 0; j < columns; j++)
                {
                    System.out.print("Enter value for position [" + i + "][" + j + "]: ");
                    int2Darray[i][j] = Integer.parseInt(scn.nextLine());
                }
            }
            System.out.println("\nThe integer matrix you entered is:");
            display2DArray(int2Darray);

            int sum = sum2DArray(int2Darray);
            System.out.println("\nThe sum of all values in the matrix is: " + sum);

        }
        else if (dataTypeChoice == 2)
        {
            double[][] double2DArray = new double[rows][columns];

            System.out.println("Enter double values for the matrix:");

            for (int i = 0; i < rows; i++)
            {
                for (int j = 0; j < columns; j++)
                {
                    System.out.print("Enter value for position [" + i + "][" + j + "]: ");
                    double2DArray[i][j] = Double.parseDouble(scn.nextLine());
                }
            }
            System.out.println("\nThe double matrix you entered is:");
            display2DArray(double2DArray);

            double sum = sum2DArray(double2DArray);
            System.out.println("\nThe sum of all values in the matrix is: " + sum);

        }
        else if (dataTypeChoice == 3)
        {
            String[][] string2DArray = new String[rows][columns];

            System.out.println("Enter String values for the matrix:");

            for (int i = 0; i < rows; i++)
            {
                for (int j = 0; j < columns; j++)
                {
                    System.out.print("Enter value for position [" + i + "][" + j + "]: ");
                    string2DArray[i][j] = scn.nextLine();
                }
            }

            System.out.println("\nThe String matrix you entered is:");
            display2DArray(string2DArray);

        }
        else
        {
            System.out.println("Invalid data type choice. Exiting program.");
        }
        scn.close();
    }
    public static void display2DArray(int[][] array2D)
    {
        for (int i = 0; i < array2D.length; i++)
        {
            for (int j = 0; j < array2D[i].length; j++)
            {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void display2DArray(double[][] array2D)
    {
        for (int i = 0; i < array2D.length; i++)
        {
            for (int j = 0; j < array2D[i].length; j++)
            {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void display2DArray(String[][] array2D)
    {
        for (int i = 0; i < array2D.length; i++)
        {
            for (int j = 0; j < array2D[i].length; j++)
            {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static int sum2DArray(int[][] array2D)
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
    public static double sum2DArray(double[][] array2D)
    {
        double sum = 0.0;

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