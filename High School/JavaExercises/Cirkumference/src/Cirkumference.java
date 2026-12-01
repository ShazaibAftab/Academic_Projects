// Shazaib Aftab
// Starshape Review 1 Lab
// October 8th, 2024
// The program uses mathematical operations to calculate the area of the circle and the circumference based on the inputted radius.

import java.util.Scanner;

public class Cirkumference
{
    public static double calculateCircumference(double radius)
    {
        return 2 * Math.PI * radius;
    }

    public static double calculateArea(double radius)
    {
        return Math.PI * Math.pow(radius, 2);
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        double radius;

        while (true)
        {
            System.out.print("Enter the radius of the circle (or enter -1 to exit): ");
            radius = scanner.nextDouble();

            if (radius == -1)
            {
                break;
            }

            if (radius <= 0)
            {
                System.out.println("Invalid input. The radius must be a positive number.");

                continue;
            }

            double circumference = calculateCircumference(radius);
            double area = calculateArea(radius);

            System.out.println("For a circle with radius " + radius + ":");
            System.out.printf("Circumference: %.2f\n", circumference);
            System.out.printf("Area: %.2f\n", area);
        }

        scanner.close();
    }
}