// Shazaib Aftab
// Panda Lab 5
// December 8th, 2024

import java.util.Scanner;

public class Panda
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        while (true)
        {
            System.out.println("How many pandas are in the room? (input a number)");
            int input = Integer.parseInt(scn.nextLine());

            if (input >= 0)
            {
                System.out.println("The pandas have " + pandaEars(input) + " ears in total.");
                System.out.println("Again? y/n:");
                String choice = scn.nextLine();

                if (choice.toLowerCase().equals("y"))
                {
                    continue;
                }
                else
                {
                    System.exit(0);
                }
            }  
            else
            {
                System.out.println("Please enter a valid number.");
                continue;
            }
            scn.close();   
        }
    }
    public static int pandaEars(int numberOfEars)
    {
        if (numberOfEars > 0)
        {
            return pandaEars(numberOfEars - 1) + 2;
        }
        else
        {
            return 0;
        }
    }
}
