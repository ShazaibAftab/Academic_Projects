// Shazaib Aftab
// CountVowel Lab 5
// December 4th, 2024

import java.util.Scanner;

public class CountVowel
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);
        
        while (true)
        {

            System.out.println("Enter some text:");
            String input = scn.nextLine();

            int[][] vowels = getAllVowels(input);
            System.out.printf("# of A's = %d", vowels[0][0]);
            System.out.printf("\n# of E's = %d", vowels[1][0]);
            System.out.printf("\n# of I's = %d", vowels[2][0]);
            System.out.printf("\n# of O's = %d", vowels[3][0]);
            System.out.printf("\n# of U's = %d", vowels[4][0]);
            System.out.println("\nDo you wish to continue? y/n:");
            String choice = scn.nextLine();

            if (choice.equals("y"))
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
    public static int[][] getAllVowels(String s)
    {
        int[][] vowels = {{0}, {0}, {0}, {0}, {0}};

        for (int i = 0; i < s.length(); i++)
        {
            if (s.charAt(i) == 'a')
            {
                vowels[0][0] += 1;
            }
            else if (s.charAt(i) == 'e')
            {
                vowels[1][0] += 1;
            }
            else if (s.charAt(i) == 'i')
            {
                vowels[2][0] += 1;
            }
            else if (s.charAt(i) == 'o')
            {
                vowels[3][0] += 1;
            }
            else if (s.charAt(i) == 'u')
            {
                vowels[4][0] += 1;
            }
        }
        return vowels;
    }
}