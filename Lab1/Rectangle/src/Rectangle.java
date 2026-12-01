public class Rectangle
{
    public static void main(String[] args) throws Exception
    {
        RectanglePrint('x', 6, 5);
    }

    public static void RectanglePrint(char c, int width, int height)
    {
        for (int i = 0; i < height; i++)
        {
            for (int j = 0; j < width; j++)
            {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}
