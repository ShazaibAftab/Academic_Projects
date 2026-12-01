import java.util.Scanner;

public class Alien
{
    public static void main(String[] args) throws Exception
    {
        Scanner input = new Scanner(System.in);
        int eyes = 0;
        int antenna = 0;

        System.out.println("How many antenna did the Alien have?");
        antenna = Integer.parseInt(input.nextLine());

        System.out.println("How many eyes did the Alien have?");
        eyes = Integer.parseInt(input.nextLine());

        input.close();

        if (antenna < 0 || eyes < 0)
        {
            System.out.println("Counts cannot be negative.");
            return;
        }

        boolean found = false;
        if (antenna >= 3 && eyes <= 4)
        {
            System.out.println("TroyMartian");
            found = true;
        }
        if (antenna <= 6 && eyes >= 2)
        {
            System.out.println("VladSaturnian");
            found = true;
        }
        if (antenna <= 2 && eyes <= 3)
        {
            System.out.println("GraemeMercurian");
            found = true;
        }
        if (!found)
        {
            System.out.println("No matching species.");
        }
    }
}
