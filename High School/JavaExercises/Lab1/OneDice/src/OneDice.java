import java.util.Random;
import java.util.Scanner;

public class OneDice
{
    public static void main(String[] args) throws Exception
    {
        Scanner input = new Scanner(System.in);

        while (true)
        {
            Roll();
            String response = input.nextLine().toUpperCase();

            if (response.equals("Y"))
            {
                continue;
            }

            else if (response.equals("N"))
            {
                break;
            }
            
        }
        input.close();
    }
    
    public static void Roll()
    {
        Random rnd = new Random();
        int rnd_int = rnd.nextInt(6) + 1;
        System.out.println("You rolled a " + rnd_int + "! Roll again? (Y/N)");
    }
}