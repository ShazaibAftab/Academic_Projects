public class MergeSort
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
            mergeSortRow(num[i]);
        }

        System.out.println("\nSorted array (by row): ");
        printArrayRow(num);

        mergeSort(num);
        System.out.println("\nSorted array: ");
        printArray(num);
    }
    public static void mergeSortRow(int[] arr)
    {
        int n = arr.length;

        if (n < 2)
        {
            return;
        }

        int midIndex = n / 2;
        int[] leftHalf = new int[midIndex];
        int[] rightHalf = new int[n - midIndex];

        for (int i = 0; i < midIndex; i++)
        {
            leftHalf[i] = arr[i];
        }
        for (int i = midIndex; i < n; i++)
        {
            rightHalf[i - midIndex] = arr[i];
        }

        mergeSortRow(leftHalf);
        mergeSortRow(rightHalf);

        merge(arr, leftHalf, rightHalf);
    }
    public static void mergeSort(int[][] arr)
    {
        int cols = 0;
        int rows = arr.length;

        for (int i = 0; i < rows; i++)
        {
            cols = arr[i].length;
        }
        
        int n = rows * cols;
        int[] flattened = new int[n];
        int index = 0;

        for (int[] row : arr)
        {
            for (int value : row)
            {
                flattened[index++] = value;
            }
        }
    
        mergeSortRow(flattened);
        index = 0;

        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < cols; j++)
            {
                arr[i][j] = flattened[index++];
            }
        }
    }    
    private static void merge(int[] arr, int[] leftHalf, int[] rightHalf)
    {
        int leftSize = leftHalf.length, rightSize = rightHalf.length, i = 0, j = 0, k = 0;

        while (i < leftSize && j < rightSize)
        {
            if (leftHalf[i] <= rightHalf[j])
            {
                arr[k] = leftHalf[i];
                i++;
            }
            else
            {
                arr[k] = rightHalf[j];
                j++;
            }
            k++;
        }
        while (i < leftSize)
        {
            arr[k] = leftHalf[i];
            i++;
            k++;
        }
        while (j < rightSize)
        {
            arr[k] = rightHalf[j];
            j++;
            k++;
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