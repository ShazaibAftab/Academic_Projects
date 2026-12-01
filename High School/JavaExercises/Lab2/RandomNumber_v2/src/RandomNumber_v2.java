// Shazaib Aftab
// Starshape Review 1 Lab
// October 9th, 2024
// The program uses the Random class to generate a random number between 1 and high.

import java.util.Random;

public class RandomNumber_v2
{
    public static int randNum(int high)
    {
        Random rnd = new Random();
        return rnd.nextInt(high) + 1;
    }

    public static void main(String[] args) throws Exception
    {
        System.out.println("Random number between 1 and 10: " + randNum(10));
        
        System.out.println("Random number between 1 and 100: " + randNum(100));
    }
}
