// Shazaib Aftab
// Fibonacci Lab 5
// December 9th, 2024

import java.util.Scanner;

public class Fibonacci
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        while (true)
        {

            System.out.println("Enter a number:");
            int input = Integer.parseInt(scn.nextLine());

            if (input < 0 || input > 46)
            {
                System.out.println("Please enter an integer from 0 to 46.");
                continue;
            }
            System.out.println("Fibonacci number: " + getFibonacci(input));
            System.out.println("Again? y/n:");
            String choice = scn.nextLine();

            if (choice.toLowerCase().equals("y"))
            {
                continue;
            }
            else
            {
                System.exit(0);
            }
            scn.close();
        }
    }
    private static final int[] memo = new int[47];

    public static int getFibonacci(int n)
    {
        if (n < 0 || n > 46) throw new IllegalArgumentException("Use a number from 0 to 46.");
        if (n > 1 && memo[n] != 0) return memo[n];
        if (n == 0)
        {
            return 0;
        }
        else if (n == 1 || n == 2)
        {
            return 1;
        }
        else
        {
            return memo[n] = getFibonacci(n - 1) + getFibonacci(n - 2);
        }
    }
}
