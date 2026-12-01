import java.util.Scanner;

public class MarksArrayV2
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("How many marks would you like to enter?");
        int markAmount = Integer.parseInt(scn.nextLine());
        double[] marks = new double[markAmount];

        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ":");
            marks[i] += scn.nextDouble();
        }
        marksArray(marks);
        getAverage(marks, markAmount);
        scn.close();
    }
    public static void marksArray(double[] marks)
    {
        System.out.println("These are your marks:");
        System.out.println("\n");

        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ":" + marks[i]);
        }
    }
    public static void getAverage(double[] marks, int markAmount)
    {
        double sum = 0;
        System.out.println("Here is your average: ");

        for (int i = 0; i < marks.length; i++)
        {
            sum += marks[i];
        }
        double average = sum / markAmount;
        System.out.print(average);
    }
}
