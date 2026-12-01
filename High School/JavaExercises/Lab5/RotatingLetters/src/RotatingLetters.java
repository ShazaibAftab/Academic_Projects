// Shazaib Aftab
// RotatingLetters Lab 5
// December 6th, 2024

import java.util.Scanner;

public class RotatingLetters
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("Enter some word (max 30):");
            String input = scn.nextLine();

            if (input.length() <= 30)
            {
                if (checkRotation(input.toUpperCase()) == true)
                {
                    System.out.println("Can be rotated.");
                }
                else
                {
                    System.out.println("Cannot be rotated.");
                }
                System.out.println("Again? y/n:");
                choice = scn.nextLine().toLowerCase().charAt(0);
            }
            else
            {
                System.out.println("Word does not meet requirements.");
                continue;
            }
        }
        scn.close();
    }
    public static boolean checkRotation(String s)
    {
        int res = 0;

        for (char c : s.toCharArray())
        {
            if (c != 'H' && c != 'I' && c != 'N' && c != 'O' && c != 'S' && c != 'X' && c != 'Z' && c != ' ')
            {
                res++;
            }
        }

        if (res > 0)
        {
            return false;
        }
        else
        {
            return true;
        }
    }
}
