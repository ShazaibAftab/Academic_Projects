public class SelectionSort
{
    public static void main(String[] args) throws Exception
    {
        int[][] num =
        {
            {5, 16, 7, 8},
            {25, 46, 67, 88},
            {79, 110, 121, 12}
        };

        System.out.println("Original array:");
        printArray(num);
        System.out.println();

        for (int i = 0; i < num.length; i++)
        {
            selectionSortRow(num[i]);
        }

        System.out.println("\nSorted array (by row):");
        printArrayRow(num);

        selectionSort(num);
        System.out.println("\nSorted array:");
        printArray(num);
    }
    public static void selectionSortRow(int[] row)
    {
        for (int i = 0; i < row.length - 1; i++)
        {
            int minIndex = i;

            for (int j = i + 1; j < row.length; j++)
            {
                if (row[j] < row[minIndex])
                {
                    minIndex = j;
                }
            }

            int temp = row[i];
            row[i] = row[minIndex];
            row[minIndex] = temp;
        }
    }
    public static void selectionSort(int[][] num)
    {
        int i = 0;
        int rows = num.length;
        int cols = num[i].length;

        for (; i < rows * cols - 1; i++)
        {
            int minIndex = i;

            for (int j = i + 1; j < rows * cols; j++)
            {
                int currentRow = j / cols;
                int currentCol = j % cols;
                int minRow = minIndex / cols;
                int minCol = minIndex % cols;
                
                if (num[currentRow][currentCol] < num[minRow][minCol])
                {
                    minIndex = j;
                }
            }

            int currentRow = i / cols;
            int currentCol = i % cols;
            int minRow = minIndex / cols;
            int minCol = minIndex % cols;
            
            int temp = num[currentRow][currentCol];
            num[currentRow][currentCol] = num[minRow][minCol];
            num[minRow][minCol] = temp;
        }
    }
    public static void printArray(int[][] arr)
    {
        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
        }
    }
    public static void printArrayRow(int[][] arr)
    {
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