// Shazaib Aftab
// Starshape Review 1 Lab
// October 9th, 2024
// The program uses the Random class to generate a random number between min and max, then it adds the parameter step twice and picks a random number from that series.

import java.util.Random;

public class RandomNumber_v3
{
    public static int randNum(int min, int max, int step)
    {
        Random rnd = new Random();
        int rndnum = rnd.nextInt(max - min) + min;
        int nextNum1 = rndnum + step;
        int nextNum2 = rndnum + (2 * step);

        System.out.println("Generated series: " + rndnum + ", " + nextNum1 + ", " + nextNum2 + ".");

        int[] series = {rndnum, nextNum1, nextNum2};
        int result = series[rnd.nextInt(3)];
        
        System.out.println("Randomly selected number from the series: " + result);

        return result;
    }

    public static void main(String[] args) throws Exception
    {
        randNum(10, 25, 5);
    }
}
