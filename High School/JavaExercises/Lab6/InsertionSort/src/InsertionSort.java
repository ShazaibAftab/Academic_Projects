public class InsertionSort
{
    public static void main(String[] args) throws Exception
    {
        int[][] num =
        {
            {5, 16, 7, 8},
            {25, 46, 67, 88},
            {79, 110, 121, 12}
        };

        System.out.println("Original array: ");
        printArray(num);
        System.out.println();

        for (int i = 0; i < num.length; i++)
        {
            insertionSortRow(num[i]);
        }

        System.out.println("\nSorted array (by row): ");
        printArrayRow(num);

        insertionSort(num);
        System.out.println("\nSorted array: ");
        printArray(num);
    }
    public static void insertionSort(int[][] num)
    {
        int i = 1;
        int rows = num.length;
        if (rows == 0) return;
        int cols = num[0].length;

        for (; i < rows * cols; i++)
        {
            int currentRow = i / cols;
            int currentCol = i % cols;

            int current = num[currentRow][currentCol];
            int j = i - 1;

            while (j >= 0)
            {
                int prevRow = j / cols;
                int prevCol = j % cols;

                if (num[prevRow][prevCol] > current)
                {
                    num[(j + 1) / cols][(j + 1) % cols] = num[prevRow][prevCol];
                    j--;
                }
                else
                {
                    break;
                }
            }

            num[(j + 1) / cols][(j + 1) % cols] = current;
        }
    }
    public static void insertionSortRow(int[] arr)
    {
        for (int i = 1; i < arr.length; i++)
        {
            int current = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > current)
            {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = current;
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
