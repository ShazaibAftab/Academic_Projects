// Shazaib Aftab
// check6 Lab 5
// December 9th, 2024

import java.util.Scanner;

public class check6
{
    public static void main(String[] args) throws Exception
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("Input some numbers:");
        String[] num = scn.nextLine().split(" ");

        int[] newNum = new int[num.length];
        for (int i = 0; i < num.length; i++)
        {
            newNum[i] = Integer.parseInt(num[i]);
        }

        System.out.println("The number 6 is one of the numbers inputted: " + checkNum(0, newNum));
        scn.close();
    }
    public static boolean checkNum(int index, int[] num)
    {
        if (index > num.length - 1)
        {
            return false;
        }
        else
        {
            if (num[index] == 6)
            {
                return true;
            }
            else
            {
                return checkNum(index + 1, num);
            }
        }
    }
}