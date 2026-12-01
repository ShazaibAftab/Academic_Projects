public class QuickSort
{
    public static void main(String[] args) throws Exception
    {
        int n = 0;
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
            quickSortRow(num[i], 0, num[i].length - 1);

            for (int j = 0; j < num[i].length; j++)
            {
                n = num.length * num[i].length;
            }
        }

        System.out.println("\nSorted array (by row): ");
        printArrayRow(num);

        quickSort(num, 0, n - 1);
        System.out.println("\nSorted array: ");
        printArray(num);
    }
    public static void quickSortRow(int[] arr, int low, int high)
    {
        if (low >= high) return;
        int i = low, j = high, temp;
        int x = arr[(low + high) / 2];

        do
        {
            while (arr[i] < x) i++;
            while (arr[j] > x) j--;

            if (i <= j)
            {
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        while (i <= j);

        if (low < j) quickSortRow(arr, low, j);
        if (i < high) quickSortRow(arr, i, high);
    }
    public static void quickSort(int[][] arr, int low, int high)
    {
        if (low < high)
        {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }
    public static int partition(int[][] arr, int low, int high)
    {
        int cols = 0;

        for (int i = 0; i < arr.length; i++)
        {
            cols = arr[i].length;
        }
        
        int pivot = arr[high / cols][high % cols];
        int i = low - 1;

        for (int j = low; j < high; j++)
        {
            if (arr[j / cols][j % cols] < pivot)
            {
                i++;
                swap(arr, i, j, cols);
            }
        }

        swap(arr, i + 1, high, cols);
        return i + 1;
    }
    public static void swap(int[][] arr, int index1, int index2, int cols)
    {
        int row1 = index1 / cols, col1 = index1 % cols;
        int row2 = index2 / cols, col2 = index2 % cols;

        int temp = arr[row1][col1];
        arr[row1][col1] = arr[row2][col2];
        arr[row2][col2] = temp;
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