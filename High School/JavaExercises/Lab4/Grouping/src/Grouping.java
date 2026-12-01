// Shazaib Aftab
// Grouping Lab 4
// November 25th, 2024

public class Grouping
{
    public static void main(String[] args)
    {
        String[][] names = {
            {"Abigail", "Ali", "Anderson"},
            {"Bob", "Blake", "Bryan"},
            {"Cam", "Charlie", "Clementine"},
            {"Dennis", "Diana", "Dominic"},
            {"Eden", "Elan", "Ebenezer"}
        };

        String[][] groups = new String[3][];
        
        groups[0] = new String[] {names[0][0], names[2][1], names[2][2], names[4][2]}; // Group One
        groups[1] = new String[] {names[1][0], names[1][1], names[2][0], names[4][1]}; // Group Two
        groups[2] = new String[] {names[0][1], names[0][2], names[1][2], names[4][0]}; // Group Three
        
        System.out.println("Group One:");
        displayGroup(groups[0]);
        
        System.out.println("\nGroup Two:");
        displayGroup(groups[1]);
        
        System.out.println("\nGroup Three:");
        displayGroup(groups[2]);
    }
    public static void displayGroup(String[] group)
    {
        for (String name : group)
        {
            System.out.println(name);
        }
    }
}