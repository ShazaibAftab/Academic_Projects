// Shazaib Aftab
// GroupingRandom_V2 Lab 4
// November 26th, 2024

import java.util.Random;
import java.util.Scanner;

public class GroupingRandom_V2
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        do
        {
        System.out.print("Enter the number of names: ");
        int numNames = Integer.parseInt(scn.nextLine());
        if (numNames < 1)
        {
            System.out.println("Enter at least one name.");
            continue;
        }

        String[] names = new String[numNames];

        for (int i = 0; i < numNames; i++)
        {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = scn.nextLine();
        }

        int baseGroupSize = numNames / 3;
        int extraNames = numNames % 3;

        String[][] groups = new String[3][baseGroupSize + 1];

        shuffleNames(names);

        int index = 0;
        for (int i = 0; i < 3; i++)
        {
            int groupSize = (i < extraNames) ? baseGroupSize + 1 : baseGroupSize;

            for (int j = 0; j < groupSize; j++)
            {
                groups[i][j] = names[index++];
            }
        }

        displayGroups(groups);

        System.out.print("Again? (y/n): ");
        
        String answer = scn.nextLine().trim().toLowerCase();
        if (!answer.equals("y")) break;
        } while (true);

        scn.close();
    }
    public static void shuffleNames(String[] names)
    {
        Random rand = new Random();
        for (int i = 0; i < names.length; i++)
        {
            int randomIndex = rand.nextInt(names.length);
            String temp = names[i];
            names[i] = names[randomIndex];
            names[randomIndex] = temp;
        }
    }
    public static void displayGroups(String[][] groups)
    {
        for (int i = 0; i < groups.length; i++)
        {
            System.out.println("Group " + (i + 1) + ":");
            for (int j = 0; j < groups[i].length; j++)
            {
                if (groups[i][j] != null)
                {
                    System.out.println(groups[i][j]);
                }
            }
            System.out.println();
        }
    }
}