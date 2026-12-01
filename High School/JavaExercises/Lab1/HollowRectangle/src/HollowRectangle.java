public class HollowRectangle
{
    public static void main(String[] args) throws Exception
    {
        HollowRectanglePrint('x', 6, 5);
    }

    public static void HollowRectanglePrint(char c, int width, int height)
    {
        for (int i = 0; i < height; i++)
        {
            for (int j = 0; j < width; j++)
            {
                if (i == 0 || i == height - 1 || j == 0 || j == width - 1)
                {
                    System.out.print(c);
                }
                else
                {
                    System.out.print(' ');
                }
            }
            System.out.println();
        }
    }
}
