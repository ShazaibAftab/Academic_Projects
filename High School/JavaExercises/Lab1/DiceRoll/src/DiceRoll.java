import java.util.Random;

public class DiceRoll
{
    public static void main(String[] args) throws Exception
    {
        int[] num = RollDice(0, 5);

        for (int i = 0; i < num.length; i++)
        {
            System.out.println("Roll #" + (i + 1) + ": " + num[i]);
        }
    }
    
    public static int[] RollDice(int index, int numRoll)
    {
        Random rnd = new Random();
        int[] num = new int[numRoll];

        for (int i = index; i < num.length; i++)
        {
            num[i] = rnd.nextInt(6) + 1;
        }
        return num;
    }
}