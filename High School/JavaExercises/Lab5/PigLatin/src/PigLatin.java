// Shazaib Aftab
// PigLatin Lab 5
// December 7th, 2024

import java.util.Scanner;

public class PigLatin
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("Enter some text:");
            String input = scn.nextLine();

            System.out.println("Pig Latin: " + convertToPigLatin(input));
            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    private static String convertToPigLatin(String s)
    {
        String[] words = s.split("\\s+");
        StringBuilder pigLatinSentence = new StringBuilder();

        for (String word : words)
        {
            pigLatinSentence.append(convertWordToPigLatin(word)).append(" ");
        }

        return pigLatinSentence.toString().trim();
    }
    private static String convertWordToPigLatin(String s)
    {
        if (s.isEmpty()) return s;
        s = s.toLowerCase();

        if (isVowel(s.charAt(0)))
        {
            return s + "yay";
        }

        int firstVowelIndex = -1;
        for (int i = 0; i < s.length(); i++)
        {
            if (isVowel(s.charAt(i)))
            {
                firstVowelIndex = i;
                break;
            }
        }
        
        if (firstVowelIndex == -1)
        {
            return s + "ay";
        }
        String prefix = s.substring(0, firstVowelIndex);
        String rest = s.substring(firstVowelIndex);
        return rest + prefix + "ay";
    }
    private static boolean isVowel(char c)
    {
        return "aeiou".indexOf(c) != -1;
    }
}