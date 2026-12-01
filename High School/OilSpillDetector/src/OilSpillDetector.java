// Shazaib Aftab
// Start Date: Thursday, November 14, 2024
// End Date: Wednesday, November 20, 2024
// Program Name: OilSpillDetector
/*
 * Decription: This program reads the first two integer values on the input.txt file to set
 * the sizes of the first and second array in the 2d array using a method called loadGrid. The 
 * program then detects the areas of interest and oil globs that are adjacent to the area(s) of
 * interest vertically and horizontally by using the methods DetectArea and DetectGlobs (Oil
 * spills are represent with '#', Areas of interest are represent with 'A' and water is
 * represented with '.').
 */

import java.io.*;

public class OilSpillDetector
{
    /* These values are used throughout the class to:
     * (1) rows and cols are used to store the sizes of the first and second arrays
     * (2) grid character array is used to iterate across each element (elements are '.', '#', and 'A')
     * (3) visited boolean array is used to iterate across each area of interest(s) ('A') and connected oil spill(s) ('#')
     */
    private static int rows, cols;
    private static char[][] grid;
    private static boolean[][] visited;

    // The main method outputs the values returned by the loadGrid method, printGrid method, DetectArea method, and DetectGlobs method
    public static void main(String[] args)
    {
        try
        {
            File fileName = new File(args.length > 0 ? args[0] : "src/input.txt");
            String absolute = fileName.getAbsolutePath();
            // Load the grid from the input file
            grid = loadGrid(absolute);  // character array grid's size is assigned to the values inputted in input.txt via loadGrid method

            // Displays the original grid
            System.out.println("Original Grid:");
            printGrid(grid);

            // Detects the area of interest and its position and states it
            int[] areaOfInterest = DetectArea(grid);

            if (areaOfInterest[0] != -1)
            {
                System.out.printf("Area of interest detected at row %d column %d\n", areaOfInterest[0] + 1, areaOfInterest[1] + 1);
                // Counts the number of oil globs and states it
                int oilGlobs = DetectGlobs(areaOfInterest, grid);
                System.out.println("Number of Oil Globs is " + oilGlobs);
            }
            else
            {
                System.out.println("Area of interest not found!");
            }
        }
        catch (IOException e)
        {
            System.out.println("Error reading the input file: " + e.getMessage());
        }
    }
    public static char[][] loadGrid(String filename) throws IOException
    {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename)))
        {
            String rowLine = reader.readLine(), colLine = reader.readLine();
            if (rowLine == null || colLine == null) throw new IOException("Missing grid dimensions.");
            try
            {
                rows = Integer.parseInt(rowLine.trim());
                cols = Integer.parseInt(colLine.trim());
            }
            catch (NumberFormatException e) { throw new IOException("Grid dimensions must be integers."); }
            if (rows <= 0 || cols <= 0) throw new IOException("Grid dimensions must be positive.");
            char[][] loadedGrid = new char[rows][cols];
            for (int i = 0; i < rows; i++)
            {
                String line = reader.readLine();
                if (line == null || line.length() != cols) throw new IOException("Grid row has incorrect width.");
                loadedGrid[i] = line.toCharArray();
            }
            return loadedGrid;
        }
    }
    // The printGrid method states the original grid by iterating through each character and printing it line by line
    private static void printGrid(char[][] grid)
    {
        for (char[] row : grid)
        {
            System.out.println(new String(row));
        }
    }
    // The DetectArea method iterates through each grid element to search for 'A', and if it is found, it returns the location of 'A' in the grid
    public static int[] DetectArea(char[][] grid)
    {
        for (int i = 0; i < grid.length; i++)
        {
            for (int j = 0; j < grid[i].length; j++)
            {
                if (grid[i][j] == 'A')
                {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1}; // The value that is returned if area of interest is not found
    }
    // The DetectGlobs method uses another method to recursively mark the oil globs that are directly connected to 'A' horizontally or vertically, where it then counts the connected oil globs that are indirectly touching 'A' along with the ones directly connected to 'A'
    private static int DetectGlobs(int[] start, char[][] grid)
    {
        int count = 0;
        int startRow = start[0];
        int startCol = start[1];

        if (startRow == -1 || startCol == -1)
        {
            return 0;
        }

        // Initializes the visited boolean array to be used to detect oil globs
        visited = new boolean[rows][cols];

        // Mark all cells connected to the area of interest 'A'
        markConnectedArea(startRow, startCol);

        // Count the connected oil globs that are indirectly touching horizontally or vertically 'A' through other '#'
        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < cols; j++)
            {
                if (visited[i][j] && grid[i][j] == '#')
                {
                    count++;
                }
            }
        }

        return count; // Count oil cells (#), excluding the area marker A.
    }
    // The markConnectedArea method uses recursion to detect all oil globs that are directly connected to 'A' horizontally or vertically
    private static void markConnectedArea(int r, int c)
    {
        // Checks if the current cell is out of bounds, already visited, or not a target (is not '#' or 'A')
        if (!isInBounds(r, c) || visited[r][c] || (grid[r][c] != '#' && grid[r][c] != 'A'))
        {
            return;
        }

        // Marks the current cell as visited
        visited[r][c] = true;

        // markConnectedArea method is used recursively to explore each character in 4 directions (up, down, left, right)
        markConnectedArea(r - 1, c); // Checks coordinate above 'A'
        markConnectedArea(r + 1, c); // Checks coordinate below 'A'
        markConnectedArea(r, c - 1); // Checks coordinate left of 'A'
        markConnectedArea(r, c + 1); // Checks coordinate right of 'A'
    }
    // The isInBounds method returns is used in the markConnectedArea method to check if the coordinate of the grid is valid for detection
    private static boolean isInBounds(int row, int col)
    {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }
}