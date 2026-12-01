// Shazaib Aftab
// AnswerFileGenerator (part of QuizMarker) Lab 4
// November 23rd, 2024

import java.io.*;
import java.util.*;

public class AnswerFileGenerator
{
    public static void main(String[] args)
    {
        try
        {
            generateAnswers("src/key.txt");
            generateAnswers("src/input.txt");
        }
        catch (IOException e)
        {
            System.out.println("Error generating answer files.");
            e.printStackTrace();
        }
    }

    private static void generateAnswers(String filename) throws IOException
    {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        Random random = new Random();
        String[] options = {"A", "B", "C", "D"};

        for (int i = 0; i < 20; i++)
        {
            writer.write(options[random.nextInt(4)]);
            writer.newLine();
        }
        writer.close();
    }
}