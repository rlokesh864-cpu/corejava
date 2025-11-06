package Files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CountLines {
    public static void main(String[] args) {
        BufferedReader reader = null;
        int lineCount = 0;
        try{
            File file = new File("F:\\Lokesh\\sample.txt");
            reader = new BufferedReader(new FileReader(file));

            while (reader.readLine() != null) {
                lineCount++;
            }
            System.out.println("Number of lines in the file: " + lineCount);
        } catch(IOException e) {
            System.out.println("An error occured while reading the file: " + e.getMessage());
        } finally {
            try {
                if (reader != null)
                reader.close(); 
            }
            catch (IOException e) {
                System.out.println("Error closing the file: " + e.getMessage());
            }
        }
    }
}
