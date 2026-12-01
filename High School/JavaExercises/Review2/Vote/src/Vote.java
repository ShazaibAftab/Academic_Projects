// Shazaib Aftab
// Starshape Review 1 Lab
// September 14th, 2024
// This program uses scanner to read an inputted string and checks for specific characters in the string to tally up the total votes, which it then states the winner and the amount of invalid votes.
import java.util.Scanner;

public class Vote
{
    public static void main(String[] args) throws Exception
    {
        Scanner input = new Scanner(System.in);
        String Vote;
        char A = 'A';
        char B = 'B';
        int countA = 0;
        int countB = 0;
        int countInvalid = 0;
        int finalTally;
        int totalResult;
        int i;
        
        System.out.println("Enter votes here.");
        Vote = input.next().toUpperCase();
        input.close();

        for (i = 0; i < Vote.length(); i++)
        {
            if (Vote.charAt(i) == A)
            {
                countA++;
            }
            else if (Vote.charAt(i) == B)
            {
                countB++;
            }
            else
            {
                countInvalid++;
            }
        }
        
        if (countA > countB)
        {
            finalTally = countA - countB;
            totalResult = countA + countB + countInvalid;
            System.out.println("The winner is Singer A by " + finalTally + "!");
            System.out.println("There are " + countInvalid + " invalid votes out of " + totalResult + ".");
        }

        else if (countA < countB)
        {
            finalTally = countB - countA;
            totalResult = countA + countB + countInvalid;
            System.out.println("The winner is Singer B by " + finalTally + "!");
            System.out.println("There are " + countInvalid + " invalid votes out of " + totalResult + ".");
        }

        else
        {
            totalResult = countA + countB + countInvalid;
            System.out.println("The vote is tied: Singer A and Singer B each received " + countA + " votes.");
            System.out.println("There are " + countInvalid + " invalid votes out of " + totalResult + " total votes.");
        }
    }
}
