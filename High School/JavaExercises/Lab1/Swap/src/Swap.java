public class Swap
{
    public static int Swaps(int Val1, int Val2)
    {
        int temp = Val1;
        Val1 = Val2;
        Val2 = temp;
        return Val1;
    }
    
    public static void main(String[] args) throws Exception
    {
        int Val3 = 8;
        int Val4 = 10;

        System.out.println("Val3 = " + Swaps(Val3, Val4) + " and Val4 = " + Swaps(Val4, Val3));
    }
}
