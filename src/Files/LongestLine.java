package Files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LongestLine {
    public static void main(String[] args) {
        BufferedReader reader = null;
        String longestLine = " ";
        int MaxLength = 0;
        try {
            File file = new File("F:\\Lokesh\\sample.txt");
            reader = new BufferedReader(new FileReader(file));
            String currentLine;

            while ( (currentLine = reader.readLine()) != null) {
                if (currentLine.length() > MaxLength) {
                    MaxLength = currentLine.length();
                    longestLine = currentLine;
                }
            }
            if (MaxLength > 0) {
                System.out.println("Longets line in the file is: ");
                System.out.println(longestLine);
                System.out.println("Length: " + MaxLength + "characters" );
            } else {
                System.out.println("The file is empty.");
            }
        }
        catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        } finally {
            try{
                if (reader != null)
                reader.close();
            }
            catch (IOException e){
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}
