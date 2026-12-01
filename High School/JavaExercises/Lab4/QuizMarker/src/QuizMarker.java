import java.io.*;

public class QuizMarker
{
    public static void main(String[] args)
    {
        String[] student = new String[20];
        String[] answers = new String[20];

        try
        {
            loadAnswers(answers, "src/key.txt");
            loadStudent(student, "src/input.txt");

            int correctCount = 0;
            for (int i = 0; i < 20; i++)
            {
                if (student[i].equalsIgnoreCase(answers[i]))
                {
                    correctCount++;
                }
            }

            int incorrectCount = 20 - correctCount;
            System.out.println("Correct Answers: " + correctCount);
            System.out.println("Incorrect Answers: " + incorrectCount);

            if (correctCount >= 15)
            {
                System.out.println("The student passed the quiz!");
            }
            else
            {
                System.out.println("The student did not pass the quiz.");
            }
        }
        catch (IOException e)
        {
            System.out.println("Error reading files. Please make sure key.txt and input.txt exist.");
            e.printStackTrace();
        }
        catch (Exception e)
        {
            System.out.println("An unexpected error occurred.");
            e.printStackTrace();
        }
    }

    private static void loadAnswers(String[] answers, String filename) throws IOException
    {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        int i = 0;

        while ((line = reader.readLine()) != null && i < 20)
        {
            answers[i] = line.trim();
            i++;
        }
        reader.close();

        if (i < 20)
        {
            throw new IOException("File does not contain enough answers. 20 answers are required.");
        }
    }
    private static void loadStudent(String[] student, String filename) throws IOException
    {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        int i = 0;

        while ((line = reader.readLine()) != null && i < 20)
        {
            student[i] = line.trim();
            i++;
        }
        reader.close();

        if (i < 20)
        {
            throw new IOException("File does not contain enough answers. 20 answers are required.");
        }
    }
}