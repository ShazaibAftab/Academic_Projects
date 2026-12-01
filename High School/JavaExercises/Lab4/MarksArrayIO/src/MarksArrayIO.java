// Shazaib Aftab
// MarksArrayIO Lab 4
// November 23rd, 2024

import java.io.*;
import java.util.Scanner;

public class MarksArrayIO
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("How many marks would you like to enter?");
        int markAmount = Integer.parseInt(scn.nextLine());
        float[] marks = new float[markAmount];

        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ":");
            marks[i] = scn.nextFloat();
        }
        writeMark(marks);

        System.out.println("Here is your average:");
        System.out.println(getAverage(marks, markAmount));

        writeOutput(marks);
        dispOutput(marks);
        showLevel(marks, markAmount);

        scn.close();
    }
    public static void showLevel(float[] marks, int markAmount)
    {
        float average = getTotal(marks, markAmount) / markAmount;
        if (average >= 0 && average < 40) System.out.println("You are a level 1 student.");
        else if (average >= 40 && average < 60) System.out.println("You are a level 2 student.");
        else if (average >= 60 && average < 80) System.out.println("You are a level 3 student.");
        else if (average >= 80 && average <= 100) System.out.println("You are a level 4 student.");
        else System.out.println("Your average is invalid.");
    }
    public static void writeMark(float[] marks)
    {
        try (BufferedWriter output = new BufferedWriter(new FileWriter("src/Marks.txt", true)))
        {
            output.write(marks.length + "\n");
            
            for (float mark : marks)
            {
                output.write(mark + "\n");
            }
        }
        catch (IOException e)
        {
            System.out.println("An error occurred while writing to Marks.txt.");
            e.printStackTrace();
        }
    }
    public static float getAverage(float[] marks, int markAmount)
    {
        float average = getTotal(marks, markAmount) / markAmount;
        return average;
    }
    public static float getTotal(float[] marks, int markAmount)
    {
        float sum = 0;

        for (int i = 0; i < marks.length; i++)
        {
            sum += marks[i];
        }
        return sum;
    }
    public static void writeOutput(float[] marks)
    {
        try (BufferedWriter output = new BufferedWriter(new FileWriter("src/Output.txt", true)))
        {
            output.write("These are your marks:\n\n");

            for (int i = 0; i < marks.length; i++)
            {
                output.write("Mark #" + (i + 1) + ": " + marks[i] + "\n");
            }
            output.write("Here is your average:\n");
            output.write(getAverage(marks, marks.length) + "\n");
        }
        catch (IOException e)
        {
            System.out.println("An error occurred while writing to Output.txt.");
            e.printStackTrace();
        }
    }
    public static void dispOutput(float[] marks)
    {
        System.out.println("These are your marks:\n");
            
        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Here is your average:");
        System.out.println(getAverage(marks, marks.length));
    }
}
