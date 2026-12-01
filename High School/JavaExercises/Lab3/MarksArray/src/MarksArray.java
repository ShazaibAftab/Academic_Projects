import java.util.Scanner;

public class MarksArray
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("How many marks would you like to enter?");
        int markAmount = Integer.parseInt(scn.nextLine());
        int[] marks = new int[markAmount];

        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ":");
            marks[i] += scn.nextInt();
        }
        marksArray(marks);
        scn.close();
    }
    public static void marksArray(int[] marks)
    {
        System.out.println("These are your marks:");
        System.out.println("\n");

        for (int i = 0; i < marks.length; i++)
        {
            System.out.println("Mark #" + (i + 1) + ":" + marks[i]);
        }
    }
}
