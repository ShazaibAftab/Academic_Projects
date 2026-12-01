public class ShellSort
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
            shellSortRow(num[i]);
        }

        System.out.println("\nSorted array (by row): ");
        printArrayRow(num);

        shellSort(num);
        System.out.println("\nSorted array: ");
        printArray(num);
    }
    public static void shellSortRow(int[] arr)
    {
        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap /= 2)
        {
            for (int i = gap; i < n; i++)
            {
                int currentElement = arr[i];
                int insertionIndex = i;

                while (insertionIndex >= gap && arr[insertionIndex - gap] > currentElement)
                {
                    arr[insertionIndex] = arr[insertionIndex - gap];
                    insertionIndex -= gap;
                }

                arr[insertionIndex] = currentElement;
            }
        }
    }
    public static void shellSort(int[][] arr)
    {
        int cols = 0;

        for (int i = 0; i < arr.length; i++)
        {
            cols = arr[i].length;
        }

        int rows = arr.length;
        int n = rows * cols;

        for (int gap = n / 2; gap > 0; gap /= 2)
        {
            for (int i = gap; i < n; i++)
            {
                int currentElement = getElement(arr, i, cols);
                int insertionIndex = i;

                while (insertionIndex >= gap && getElement(arr, insertionIndex - gap, cols) > currentElement)
                {
                    setElement(arr, insertionIndex, getElement(arr, insertionIndex - gap, cols), cols);
                    insertionIndex -= gap;
                }

                setElement(arr, insertionIndex, currentElement, cols);
            }
        }
    }
    public static int getElement(int[][] arr, int index, int cols)
    {
        int row = index / cols;
        int col = index % cols;
        return arr[row][col];
    }
    public static void setElement(int[][] arr, int index, int value, int cols)
    {
        int row = index / cols;
        int col = index % cols;
        arr[row][col] = value;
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