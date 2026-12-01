// Shazaib Aftab
// DistinctDigit Lab 5
// December 6th, 2024

import java.util.Scanner;

public class DistinctDigit
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.print("Enter a year (max 10000): ");
            int year = Integer.parseInt(scn.nextLine());

            if (year < 0)
            {
                System.out.println("The minimum value you can enter is 0.");
                System.out.println("Again? y/n");
                choice = scn.nextLine().toLowerCase().charAt(0);
            }
            else if (year > 10000)
            {
                System.out.println("The maximum value you can enter is 10000.");
                System.out.println("Again? y/n");
                choice = scn.nextLine().toLowerCase().charAt(0);
            }
            else
            {
                System.out.println("The next year with distinct digits is: " + findNextDistinctYear(year));
                System.out.println("Again? y/n");
                choice = scn.nextLine().toLowerCase().charAt(0);
            }
        }
        scn.close();
    }
    private static int findNextDistinctYear(int year)
    {
        int nextYear = year + 1;

        while (!hasDistinctDigits(nextYear))
        {
            nextYear++;
        }
        return nextYear;
    }
    private static boolean hasDistinctDigits(int year)
    {
        boolean[] digitSeen = new boolean[10];
        
        while (year > 0)
        {
            int digit = year % 10;
            
            if (digitSeen[digit])
            {
                return false;
            }
            digitSeen[digit] = true;
            year /= 10;
        }
        return true;
    }
}