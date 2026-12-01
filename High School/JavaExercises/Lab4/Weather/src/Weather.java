// Shazaib Aftab
// Weather Lab 4
// November 24th, 2024

import java.io.*;
import java.util.*;

public class Weather
{
    private static final double minTemp = -10.0f;
    private static final double maxTemp = 35.0f;

    public static void main(String[] args)
    {
        double[][] temperatures = new double[1][30];
        generateTemperatures(temperatures);

        try (BufferedWriter output = new BufferedWriter(new FileWriter("src/Output.txt"))) {
            Scanner scn = new Scanner(System.in);

            System.out.println("What day's temperature would you like to know? (Enter 0 or leave blank to see all days)");
            String input = scn.nextLine().trim();

            if (input.isEmpty() || input.equals("0"))
            {
                output.write("Station #1:\n");
                
                for (int day = 0; day < 30; day++)
                {
                    output.write("Day " + (day + 1) + ": " + temperatures[0][day] + "°C\n");
                }
                System.out.println("Temperatures written to Output.txt for all 30 days.");
            }
            else if (isInteger(input) && isValidDay(input))
            {
                int day = Integer.parseInt(input);
                output.write("Station #1:\n");
                output.write("Day " + day + ": " + temperatures[0][day - 1] + "°C\n");
                System.out.println("Temperature for Day " + day + " written to Output.txt.");
            }
            else
            {
                System.out.println("Invalid input. Please enter a number between 1 and 30.");
            }
            scn.close();

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
    public static void generateTemperatures(double[][] temperatures)
    {
        Random rand = new Random();

        for (int i = 0; i < temperatures.length; i++)
        {
            for (int j = 0; j < temperatures[i].length; j++)
            {
                temperatures[i][j] = rand.nextDouble() * (maxTemp - minTemp) + minTemp;
            }
        }
    }
    public static boolean isValidDay(String s)
    {
        int day = Integer.parseInt(s);
        return day >= 1 && day <= 30;
    }
    public static boolean isInteger(String s)
    {
        if (s == null || s.isEmpty())
        {
            return false;
        }
        for (int i = 0; i < s.length(); i++)
        {
            if (!Character.isDigit(s.charAt(i)))
            {
                return false;
            }
        }
        return true;
    }
}