// Shazaib Aftab
// Grouping Lab 4
// November 26th, 2024

import java.util.Random;
import java.util.Scanner;

public class UltimateGrouping
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        do
        {
        System.out.print("Enter the number of names: ");
        int numNames = Integer.parseInt(scn.nextLine());

        System.out.print("Enter the number of groups: ");
        int numGroups = Integer.parseInt(scn.nextLine());
        if (numNames < 1 || numGroups < 1)
        {
            System.out.println("Names and groups must both be positive.");
            continue;
        }

        String[] names = new String[numNames];

        for (int i = 0; i < numNames; i++)
        {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = scn.nextLine();
        }

        int baseGroupSize = numNames / numGroups;
        int extraNames = numNames % numGroups;

        String[][] groups = new String[numGroups][baseGroupSize + 1];

        shuffleNames(names);

        int index = 0;
        for (int i = 0; i < numGroups; i++)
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