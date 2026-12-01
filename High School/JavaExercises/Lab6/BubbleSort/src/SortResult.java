public class SortResult
{
    private int swaps;
    private int comparisons;

    public SortResult(int swaps, int comparisons)
    {
        this.swaps = swaps;
        this.comparisons = comparisons;
    }
    public int getSwaps()
    {
        return swaps;
    }
    public int getComparisons()
    {
        return comparisons;
    }
}