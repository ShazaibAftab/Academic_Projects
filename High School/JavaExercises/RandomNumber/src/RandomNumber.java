// Shazaib Aftab
// Starshape Review 1 Lab
// October 9th, 2024
// The program uses the Random class to generate a random number between 1 and 6.

import java.util.Random;

public class RandomNumber
{
    public static int randNum()
    {
        Random rnd = new Random();
        return rnd.nextInt(6) + 1;
    }
    public static void main(String[] args) throws Exception
    {
        System.out.println("Random number: " + randNum());
    }
}
