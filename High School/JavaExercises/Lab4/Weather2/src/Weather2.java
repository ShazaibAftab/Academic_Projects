// Shazaib Aftab
// Weather2 Lab 4
// November 24th, 2024

import java.io.*;
import java.util.*;

public class Weather2
{
    private static final double minTemp = -10.0;
    private static final double maxTemp = 35.0;
    private static final String filename = "src/Output.txt";
    private static final int[] daysEachMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public static void main(String[] args)
    {
        double[][] temperatures = new double[10][365];
        generateTemperatures(temperatures);
        saveToFile(temperatures);

        try (Scanner scn = new Scanner(System.in))
        {
            while (true)
            {
                System.out.println("\nMenu:");
                System.out.println("(1). View temperatures");
                System.out.println("(2). View average temperature for a day");
                System.out.println("(3). Exit");
                System.out.print("Choose an option: ");
                
                int choice = getValidIntegerInput(scn);
                
                switch (choice)
                {
                    case 1:
                        viewTemperatures(scn, temperatures);
                        break;
                    case 2:
                        viewAverageTemperature(scn, temperatures);
                        break;
                    case 3:
                        System.out.println("Exiting program.");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
    private static void generateTemperatures(double[][] temperatures)
    {
        Random rand = new Random();
        
        for (int location = 0; location < 10; location++)
        {
            for (int day = 0; day < 365; day++) {
                temperatures[location][day] = rand.nextDouble() * (maxTemp - minTemp) + minTemp;
            }
        }
    }
    private static void saveToFile(double[][] temperatures)
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename)))
        {
            for (int location = 0; location < 10; location++)
            {
                writer.write("Location " + (location + 1) + ":\n");
                
                for (int day = 0; day < 365; day++)
                {
                    writer.write(String.format("%.2f ", temperatures[location][day]));
                }
                writer.newLine();
            }
        }
        catch (IOException e)
        {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }
    private static void viewTemperatures(Scanner scn, double[][] temperatures)
    {
        System.out.print("Station # (1-10, 0 for all locations): ");
        int station = getValidIntegerInput(scn, 0, 10);
        System.out.print("Month (1-12, 0 for all months): ");
        int month = getValidIntegerInput(scn, 0, 12);

        int firstStation = station == 0 ? 0 : station - 1;
        int lastStation = station == 0 ? temperatures.length : station;
        int startDay = month == 0 ? 0 : Arrays.stream(daysEachMonth).limit(month - 1).sum();
        int endDay = month == 0 ? 365 : startDay + daysEachMonth[month - 1];
        for (int loc = firstStation; loc < lastStation; loc++)
        {
            System.out.println("\nLocation " + (loc + 1) + ":");
            for (int day = startDay; day < endDay; day++)
            {
                System.out.printf("Day %d: %.2f°C%n", day + 1, temperatures[loc][day]);
            }
        }
    }
    private static void viewAverageTemperature(Scanner scn, double[][] temperatures)
    {
        System.out.print("Month (1-12): ");
        int month = getValidIntegerInput(scn, 1, 12);
        System.out.print("Day (1-" + daysEachMonth[month - 1] + "): ");
        int day = getValidIntegerInput(scn, 1, daysEachMonth[month - 1]);

        int dayOfYear = Arrays.stream(daysEachMonth).limit(month - 1).sum() + (day - 1);

        double total = 0;
        for (int loc = 0; loc < 10; loc++)
        {
            total += temperatures[loc][dayOfYear];
        }
        double average = total / 10;
        System.out.printf("The average temperature for the month of %s, Day %d for all locations is: %.2f°C.%n", getMonthName(month), day, average);
    }
    private static String getMonthName(int month)
    {
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        return months[month - 1];
    }
    private static int getValidIntegerInput(Scanner scn)
    {
        while (!scn.hasNextInt())
        {
            System.out.print("Invalid input. Please enter a valid integer: ");
            scn.next();
        }
        return scn.nextInt();
    }
    private static int getValidIntegerInput(Scanner scn, int min, int max)
    {
        int input;

        while (true)
        {
            input = getValidIntegerInput(scn);
            
            if (input >= min && input <= max)
            {
                break;
            }
            else
            {
                System.out.print("Please enter a valid number between " + min + " and " + max + ": ");
            }
        }
        return input;
    }
}