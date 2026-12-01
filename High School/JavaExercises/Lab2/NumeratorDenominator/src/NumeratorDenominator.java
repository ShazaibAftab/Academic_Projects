// Shazaib Aftab
// Starshape Review 1 Lab
// October 10th, 2024
// The program makes use of the div and mod operators, as well as methods to put inputs into fractions in lowest terms.

import java.util.Scanner;

public class NumeratorDenominator
{
    public static int gcd(int a, int b)
    {
        while (b != 0)
        {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void simplifyFraction(int numerator, int denominator)
    {
        int commonDivisor = gcd(Math.abs(numerator), denominator);
        numerator /= commonDivisor;
        denominator /= commonDivisor;

        int wholePart = numerator / denominator;
        int remainder = Math.abs(numerator % denominator);

        if (remainder == 0)
        {
            System.out.println("Result: " + wholePart);
        }
        else if (wholePart != 0)
        {
            System.out.println("Result: " + wholePart + " " + remainder + "/" + denominator);
        }
        else
        {
            System.out.println("Result: " + numerator + "/" + denominator);
        }
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Numerator: ");
        int numerator = scanner.nextInt();

        System.out.print("Enter Denominator: ");
        int denominator = scanner.nextInt();

        if (denominator <= 0)
        {
            System.out.println("Invalid input! The denominator must be a positive integer.");

            scanner.close();
            return;
        }

        simplifyFraction(numerator, denominator);

        scanner.close();
    }
}