// Shazaib Aftab
// TripleX Lab 5
// December 8th, 2024

import java.util.Scanner;

public class TripleX
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter some text: ");
        String input = scn.nextLine();
        System.out.println("\n# of x's = " + countX(input.toLowerCase(), "x"));
        scn.close();
    }
    public static int countX(String s, String x)
    {
        if (s.length() > 0)
        {
            if (s.substring(0, 1).equals(x))
            {
                return countX(s.substring(1), x) + 1;
            }
            else
            {
                return countX(s.substring(1), x);
            }
        }
        else return 0;
    }
}