// Shazaib Aftab
// DNA Lab 5
// December 8th, 2024

import java.util.Scanner;

public class DNA
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        char choice = 'y';

        while (choice == 'y')
        {
            System.out.println("Please enter a DNA sequence:");
            String dna = scn.nextLine().toUpperCase();

            if (!isValidDNA(dna))
            {
                System.out.println("Invalid DNA string. Please only enter A, C, G, T.");
                continue;
            }
            String reverse = getReverseDNA(dna);
            System.out.println("DNA String: " + dna);
            System.out.println("String length: " + dna.length());
            System.out.println("\nAnalysis:");
            System.out.println("String complement: " + getDNAComplement(dna));
            System.out.println("Reverse string: " + reverse);
            System.out.println("Reverse complement: " + getDNAComplement(reverse));
            System.out.println("Again? y/n:");
            choice = scn.nextLine().toLowerCase().charAt(0);
        }
        scn.close();
    }
    private static boolean isValidDNA(String dna)
    {
        for (char c : dna.toCharArray())
        {
            if (c != 'A' && c != 'C' && c != 'G' && c != 'T')
            {
                return false;
            }
        }
        return true;
    }
    private static String getReverseDNA(String dna)
    {
        char[] reverseArray = new char[dna.length()];
        char[] dnaArray = dna.toCharArray();

        for (int i = 0; i < dna.length(); i++)
        {
            reverseArray[i] = dnaArray[dna.length() - 1 - i];
        }
        return new String(reverseArray);
    }
    private static String getDNAComplement(String dna)
    {
        char[] complementArray = new char[dna.length()];
        char[] dnaArray = dna.toCharArray();

        for (int i = 0; i < dna.length(); i++)
        {
            complementArray[i] = complementBase(dnaArray[i]);
        }
        return new String(complementArray);
    }
    private static char complementBase(char base)
    {
        switch (base)
        {
            case 'A': return 'T';
            case 'T': return 'A';
            case 'C': return 'G';
            case 'G': return 'C';
            default: return base;
        }
    }
}