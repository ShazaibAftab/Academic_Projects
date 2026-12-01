// Shazaib Aftab
// SimpleEncryption_v2 Lab 5
// December 5th, 2024

import java.util.Scanner;

public class SimpleEncryption_v2
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("Enter some text:");
            String input = scn.nextLine();

            System.out.println("Enter a number you want to increment the unicode values by:");
            int increment = Integer.parseInt(scn.nextLine());

            System.out.println("Encoded message: " + getEncryption(input, increment));
            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    private static String getEncryption(String s, int n)
    {
        n = Math.floorMod(n, 26);
        StringBuilder encoded = new StringBuilder();

        for (char c : s.toCharArray())
        {
            if (Character.isLowerCase(c))
            {
                char encodedChar = (char) ('a' + (c - 'a' + n) % 26);
                encoded.append(encodedChar);
            }
            else if (Character.isUpperCase(c))
            {
                char encodedChar = (char) ('A' + (c - 'A' + n) % 26);
                encoded.append(encodedChar);
            }
            else
            {
                encoded.append(c);
            }
        }

        return encoded.toString();
    }
}