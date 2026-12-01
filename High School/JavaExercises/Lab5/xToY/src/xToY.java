// Shazaib Aftab
// xToY Lab 5
// December 9th, 2024

import java.util.Scanner;

public class xToY
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter some text:");
        String input = scn.nextLine();

        System.out.println("Here is your new string:");
        System.out.println(convertXY(input));

        long startTime = System.nanoTime();
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println(duration);

        scn.close();
    }
    public static String convertXY(String s)
    {
        if (s.length() > 0)
        {
            if (s.substring(0, 1).equals("x"))
            {
                return "y" + convertXY(s.substring(1));
            }
            else if (s.substring(0, 1).equals("X"))
            {
                return "Y" + convertXY(s.substring(1));
            }
            else
            {
                return s.charAt(0) + convertXY(s.substring(1));
            }
        }
        else
        {
            return "";
        }
    }
}