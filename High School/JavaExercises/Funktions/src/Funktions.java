// Shazaib Aftab
// Starshape Review 1 Lab
// October 8th, 2024
// The program uses methods, math, and return values to find largest number of two numbers, GCD of two numbers, to determine if a number is divisible by another, to determine if a number is a prime number, and if a character is within the alphabet (upper or lower case).

public class Funktions
{
    public static double largest(double num1, double num2)
    {
        double largestValue = (num1 > num2) ? num1 : num2;

        System.out.println("Largest of " + num1 + " and " + num2 + ": " + largestValue);

        return largestValue;
    }

    public static int greatCommDiv(int num1, int num2)
    {
        int originalNum1 = num1;
        int originalNum2 = num2;

        while (num2 != 0)
        {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }

        System.out.println("GCD of " + originalNum1 + " and " + originalNum2 + ": " + num1);

        return num1;
    }

    public static boolean isDivisible(int num1, int num2)
    {
        boolean divisible = num2 != 0 && num1 % num2 == 0;
        
        System.out.println("Is " + num1 + " divisible by " + num2 + ": " + divisible);
        
        return divisible;
    }

    public static boolean isPrime(int num)
    {
        if (num <= 1)
        {
            System.out.println("Is " + num + " prime: false");

            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++)
        {
            if (num % i == 0)
            {
                System.out.println("Is " + num + " prime: false");

                return false;
            }
        }

        System.out.println("Is " + num + " prime: true");

        return true;
    }

    public static boolean isLetter(char c)
    {
        boolean isLetter = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
        
        System.out.println("Is character '" + c + "' a letter: " + isLetter);
        
        return isLetter;
    }

    public static void main(String[] args)
    {
        largest(3.5, 7.2);
        greatCommDiv(48, 18);
        isDivisible(10, 5);
        isPrime(7);
        isLetter('A');
    }
}
