// Shazaib Aftab
// Palindrome Lab 5
// December 7th, 2024

import java.util.Scanner;

public class Palindrome
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("Enter some text:");
            String input = scn.nextLine();

            if (isPalindrome(input.replaceAll("\\s", "").toLowerCase()) == true)
            {
                System.out.println("\"" + input + "\" is a palindrome.");
            }
            else
            {
                System.out.println("\"" + input + "\" is not a palindrome.");
            }
            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    public static boolean isPalindrome(String s)
    {
        if (s == null)
        {
            return false;
        }
        else if (s.length() == 1)
        {
            return true;
        }
        else
        {
            int len = s.length() - 1;
            int counter = 0;

            for (int i = 0; i < s.length(); i++)
            {
                if (!(s.charAt(i) == s.charAt(len)))
                {
                    counter++;
                }
                len--;
            }

            if (counter != 0)
            {
                return false;
            }
            else
            {
                return true;
            }
        }
    }
}
