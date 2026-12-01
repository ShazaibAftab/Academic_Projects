import java.util.Scanner;

public class MarksArrayV3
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
            marks[i] += scn.nextDouble();
        }
        displayMarks(marks);

        System.out.println("Here is your average:");
        System.out.println(getAverage(marks, markAmount));

        letterGrade(marks, markAmount);
        scn.close();
    }
    public static void displayMarks(float[] marks)
    {
        System.out.println("These are your marks:");
        System.out.println("\n");

        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ":" + marks[i]);
        }
    }
    public static float getAverage(float[] marks, int markAmount)
    {
        float sum = 0;

        for (int i = 0; i < marks.length; i++)
        {
            sum += marks[i];
        }
        float average = sum / markAmount;
        return average;
    }
    public static void letterGrade(float[] marks, int markAmount)
    {
        float sum = 0;

        for (int i = 0; i < marks.length; i++)
        {
            sum += marks[i];
        }
        int average = (int)(sum / markAmount);
        
        if (average >= 0 && average <= 39)
        {
            System.out.println("You are an F grade student.");
        }
        else if (average >= 40 && average <= 49)
        {
            System.out.println("You are an E grade student.");
        }
        else if (average >= 50 && average <= 59)
        {
            System.out.println("You are a D grade student.");
        }
        else if (average >= 60 && average <= 69)
        {
            System.out.println("You are a C grade student.");
        }
        else if (average >= 70 && average <= 79)
        {
            System.out.println("You are a B grade student.");
        }
        else if (average >= 80 && average <= 100)
        {
            System.out.println("You are an A grade student.");
        }
    }
}
