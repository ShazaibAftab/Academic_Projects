import java.util.Scanner;
import java.util.Random;

public class BSimulator
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            int[] arrFive = new int[5];
            int[] arrTen = new int[10];
            int[] arrFifty = new int[50];
            int[] arrOneHundred = new int[100];
            int[] arrFiveHundred = new int[500];
            int[] arrOneThousand = new int[1000];
            int[][] values = {arrFive, arrTen, arrFifty, arrOneHundred, arrFiveHundred, arrOneThousand};

            System.out.println("\nArray Size      # swaps      # comparisons");
            System.out.println("=======================================");
            int[][] statistics = bubbleSort(values, 1000);
            for (int i = 0; i < values.length; i++)
            {
                System.out.printf("%10d %12d %18d%n", values[i].length,
                        statistics[i][0], statistics[i][1]);
            }
            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    public static int[][] bubbleSort(int[][] arr, int rndNum)
    {
        Random rnd = new Random();

        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                arr[i][j] = rnd.nextInt(rndNum);
            }
        }
        
        int[][] statistics = new int[arr.length][2];
        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length - 1; j++)
            {
                for (int k = 0; k < arr[i].length - j - 1; k++)
                {
                    statistics[i][1]++;
                    if (arr[i][k] > arr[i][k + 1])
                    {
                        int temp = arr[i][k];
                        arr[i][k] = arr[i][k + 1];
                        arr[i][k + 1] = temp;
                        statistics[i][0]++;
                    }
                }
            }
        }
        return statistics;
    }
}
