// Shazaib Aftab
// Grouping Lab 4
// November 25th, 2024

import java.util.Random;
import java.util.Scanner;

public class GroupingRandom
{
    public static void main(String[] args)
    {
        String[][] names = {
            {"Abigail", "Ali", "Anderson"},
            {"Bob", "Blake", "Bryan"},
            {"Cam", "Charlie", "Clementine"},
            {"Dennis", "Diana", "Dominic"},
            {"Eden", "Elan", "Ebenezer"}
        };

        String[] flattenedNames = new String[15];

        int index = 0;
        for (int i = 0; i < names.length; i++)
        {
            for (int j = 0; j < names[i].length; j++)
            {
                flattenedNames[index++] = names[i][j];
            }
        }
        Scanner scn = new Scanner(System.in);

        while (true)
        {
            shuffleNames(flattenedNames);
            String[][] groups = new String[3][5];

            index = 0;
            for (int i = 0; i < 3; i++)
            {
                for (int j = 0; j < 5; j++)
                {
                    groups[i][j] = flattenedNames[index++];
                }
            }

            for (int i = 0; i < groups.length; i++)
            {
                System.out.println("Group " + (i + 1) + ":");
                displayGroup(groups[i]);
            }

            System.out.print("Again? (y/n): ");
            String answer = scn.nextLine().trim().toLowerCase();

            if (!answer.equals("y"))
            {
                break;
            }
        }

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
    public static void displayGroup(String[] group)
    {
        for (String name : group)
        {
            System.out.println(name);
        }
        System.out.println();
    }
}