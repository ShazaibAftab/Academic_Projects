// Shazaib Aftab
// SimpleEncryption Lab 5
// December 5th, 2024

import java.util.Scanner;

public class SimpleEncryption
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("Enter some text:");
            String input = scn.nextLine();

            System.out.println("Encoded message: " + getEncryption(input));
            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    private static String getEncryption(String s)
    {
        StringBuilder encoded = new StringBuilder();

        for (char c : s.toCharArray())
        {
            if (Character.isLowerCase(c))
            {
                char encodedChar = (char) ('a' + (c - 'a' + 2) % 26);
                encoded.append(encodedChar);
            }
            else if (Character.isUpperCase(c))
            {
                char encodedChar = (char) ('A' + (c - 'A' + 2) % 26);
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