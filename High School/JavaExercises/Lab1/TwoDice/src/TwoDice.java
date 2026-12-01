import java.util.Random;
import java.util.Scanner;

public class TwoDice
{
    public static void main(String[] args) throws Exception
    {
        Scanner input = new Scanner(System.in);

        while (true)
        {
            diceRoll2();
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
    
    public static void diceRoll2()
    {
        Random rnd = new Random();
        int rnd_int = rnd.nextInt(6) + 1;
        int rnd_int2 = rnd.nextInt(6) + 1;
        int totalRoll = rnd_int + rnd_int2;
        System.out.println("You rolled a " + rnd_int + " and a " + rnd_int2 + "! Your total is: " + totalRoll + " Roll again? (Y/N)");
    }
}