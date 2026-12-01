// Shazaib Aftab
// Starshape Review 1 Lab
// October 8th, 2024
// The program uses mathematical operations and conditions to implement factorials.

import java.util.Scanner;

public class Faktorial
{
    public static long factorial(int num)
    {
        if (num < 0 || num > 20) throw new IllegalArgumentException("Use a number from 0 to 20.");
        long result = 1;

        for (int i = num; i > 1; i--)
        {
            result *= i;
        }

        return result;
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int number;

        while (true)
        {
            System.out.print("Enter a non-negative integer to calculate its factorial (or enter -1 to exit): ");
            number = scanner.nextInt();

            if (number == -1)
            {
                System.out.println("Exiting the program.");

                break;
            }

            if (number < 0 || number > 20)
            {
                System.out.println("Invalid input. Use an integer from 0 to 20.");

                continue;
            }

            System.out.println(number + "! = " + factorial(number));
        }

        scanner.close();
    }
}
