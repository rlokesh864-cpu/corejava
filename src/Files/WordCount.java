package Files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class WordCount {
    public static void main(String[] args) {
        String filePath = "F:\\Lokesh\\Core Java\\sample.txt";
        int wordCount = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath)))
        {
            String line;

            while ((line = br.readLine()) != null) {
                String[] words = line.trim().split("\\s");
                if (! line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }
            System.out.println("Total word count: " + wordCount);
        }
        catch(IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
