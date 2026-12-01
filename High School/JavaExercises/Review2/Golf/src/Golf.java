import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.util.Scanner;

public class Golf
{
    public static void main(String[] args) throws Exception
    {
        try
        {
            BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"));
            Scanner input = new Scanner(System.in);
            int num = 0;
            int i = 0;
            System.out.println("How many data");
            num = Integer.parseInt(input.nextLine());
            writer.write(num + "\n");

            int[] MyArr = new int[num];

            for (i = 0; i < MyArr.length; i++)
            {
                System.out.println("Enter data #" + (i + 1));
                MyArr[i] = Integer.parseInt(input.nextLine());
                writer.write(MyArr[i] + "\n");
            }

            writer.close();

            System.out.println("I'm about to display my content");

            BufferedReader reader = new BufferedReader(new FileReader("output.txt"));
            int numLoop = Integer.parseInt(reader.readLine());

            for (i = 0; i < numLoop; i++)
            {
                System.out.println(reader.readLine());
            }
            
            reader.close();
            input.close();
        }
        
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}

