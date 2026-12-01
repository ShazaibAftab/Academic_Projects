// Shazaib Aftab
// Starshape Review 1 Lab
// September 13th, 2024
// This program uses scanner to read the inputted integers, where it then uses mathematical operators to determine the age of the eldest child.
import java.util.Scanner;

public class SimpleAlgorithm
{
    public static void main(String[] args) throws Exception
    {
        Scanner input = new Scanner(System.in);
        int ageY = 0;
        int ageM = 0;
        int ageO = 0;

        while (true)
        {
            System.out.println("What is the age of the youngest child?");
            
            if (input.hasNextInt())
            {
                ageY = Integer.parseInt(input.nextLine());
                break;
            }
            else
            {
                System.out.println("Please enter a valid age");
                input.nextLine();
            }
        }

        while (true)
        {
            System.out.println("What is the age of the middle child?");
            
            if (input.hasNextInt())
            {
                ageM = Integer.parseInt(input.nextLine());
                break;
            }
            else
            {
                System.out.println("Please enter a valid age");
                input.nextLine();
            }
        }

        ageO = ageM;
        ageO += ageM - ageY;
        System.out.println("The age of the oldest child is " + ageO);
        input.close();
    }
}
